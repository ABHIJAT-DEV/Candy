package dev.jason.gboardpatches.patches.gboard.shared

import app.morphe.patcher.patch.BytecodePatchContext
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableClass
import app.morphe.patcher.util.proxy.mutableTypes.MutableField
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.FiveRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import com.android.tools.smali.dexlib2.iface.reference.MethodReference
import dev.jason.gboardpatches.patches.gboard.shared.generated.GboardVersionBindings
import dev.jason.gboardpatches.patches.gboard.shared.runtimeabi.RuntimeAbiCatalog
import dev.jason.gboardpatches.patches.gboard.shared.runtimeabi.RuntimeCallId
import dev.jason.gboardpatches.patches.shared.Constants.COMPATIBILITY_GBOARD
import java.util.WeakHashMap

internal fun interface GboardPointerOwnerTransformation {
    fun apply(
        ownerClass: MutableClass,
        selectedFeatures: Collection<GboardPointerOwnerFeatureSpec>,
    )
}

internal enum class GboardPointerOwnerFeature {
    ENGLISH_QWERTY,
}

internal data class GboardPointerOwnerFeatureSpec(
    val feature: GboardPointerOwnerFeature,
    val transformation: GboardPointerOwnerTransformationAdapter,
)

internal val GBOARD_POINTER_OWNER_COMPOSITION_ORDER = listOf(
    GboardPointerOwnerFeature.ENGLISH_QWERTY,
)

internal fun interface GboardPointerOwnerTransformationAdapter {
    fun apply(context: GboardPointerOwnerTransformationContext)
}

internal val gboardPointerOwnerTransformation = GboardPointerOwnerTransformation { ownerClass, specs ->
    if (specs.isEmpty()) return@GboardPointerOwnerTransformation
    val selected = specs.validatePointerOwnerSpecs()
    val plan = GboardPointerOwnerTransformationPlan.preflight(ownerClass, selected)
    plan.commit()
}

private data class GboardPointerOwnerTransformationPlan(
    val ownerClass: MutableClass,
    val committedFields: List<MutableField>?,
    val committedMethods: List<MutableMethod>?,
) {
    fun commit() {
        val fields = committedFields ?: return
        val methods = checkNotNull(committedMethods)
        ownerClass.fields.clear()
        ownerClass.fields.addAll(fields)
        ownerClass.methods.clear()
        ownerClass.methods.addAll(methods)
    }

    companion object {
        fun preflight(
            ownerClass: MutableClass,
            selected: Map<GboardPointerOwnerFeature, GboardPointerOwnerFeatureSpec>,
        ): GboardPointerOwnerTransformationPlan {
            ownerClass.validatePointerOwnerBindings(selected.keys)
            selected.keys.verifyPointerOwnerRuntimeAbis()
            val live = GboardPointerOwnerTransformationContext.from(ownerClass)
            if (live.hasAnyTransformationState()) {
                live.verifyCompleteTransformation(selected.keys)
                live.verifyExactNormalizedLifecycleState(selected.keys)
                return GboardPointerOwnerTransformationPlan(ownerClass, null, null)
            }
            live.pointerOwnerMethod.requireSupportedPointerOwnerStock()
            live.requireExactSelectedLifecycleStock(selected.keys)

            val candidate = MutableClass(ownerClass)
            val candidateContext = GboardPointerOwnerTransformationContext.from(candidate)
            GBOARD_POINTER_OWNER_COMPOSITION_ORDER.forEach { feature ->
                selected[feature]?.transformation?.apply(candidateContext)
            }
            candidateContext.verifyCompleteTransformation(selected.keys)
            candidateContext.verifyExactNormalizedLifecycleState(selected.keys)

            return GboardPointerOwnerTransformationPlan(
                ownerClass = ownerClass,
                committedFields = candidate.fields.toList(),
                committedMethods = candidate.methods.toList(),
            )
        }
    }
}

private fun Collection<GboardPointerOwnerFeatureSpec>.validatePointerOwnerSpecs():
    Map<GboardPointerOwnerFeature, GboardPointerOwnerFeatureSpec> {
    check(
        GBOARD_POINTER_OWNER_COMPOSITION_ORDER.size ==
            GBOARD_POINTER_OWNER_COMPOSITION_ORDER.distinct().size &&
            GBOARD_POINTER_OWNER_COMPOSITION_ORDER.toSet() ==
            GboardPointerOwnerFeature.entries.toSet()
    ) { "Invalid canonical pointer-owner composition order" }
    val grouped = groupBy(GboardPointerOwnerFeatureSpec::feature)
    grouped.forEach { (feature, matching) ->
        check(matching.map(GboardPointerOwnerFeatureSpec::transformation).distinct().size == 1) {
            "Conflicting pointer-owner feature spec for $feature"
        }
        check(matching.size == 1) { "Duplicate pointer-owner feature intent for $feature" }
    }
    return GBOARD_POINTER_OWNER_COMPOSITION_ORDER.mapNotNull { feature ->
        grouped[feature]?.singleOrNull()?.let { spec -> feature to spec }
    }.toMap(LinkedHashMap())
}

private fun MutableMethod.requireSupportedPointerOwnerStock() {
    check(GboardVersionBindings.targetVersion == "18.8.3") {
        "Unsupported Gboard pointer-owner stock contract for ${GboardVersionBindings.targetVersion}"
    }
    requireExactPointerOwnerStockShape()
}

private fun MutableMethod.requireExactPointerOwnerStockShape() {
    val methodImplementation = implementation
        ?: error("No instructions in formal pointer-owner target")
    val instructions = methodImplementation.instructions
    val finishIndex = indexOfFirstMethodCall(
        GboardVersionBindings.pointerFinish.ownerDescriptor,
        GboardVersionBindings.pointerFinish.name,
        GboardVersionBindings.pointerFinish.returnType,
        GboardVersionBindings.pointerFinish.parameterTypes,
    )
    val preResetIndex = indexOfFirstMethodCall(
        GboardVersionBindings.pointerPreReset.ownerDescriptor,
        GboardVersionBindings.pointerPreReset.name,
        GboardVersionBindings.pointerPreReset.returnType,
        GboardVersionBindings.pointerPreReset.parameterTypes,
    )
    check(
        accessFlags == AccessFlags.FINAL.value &&
            methodImplementation.registerCount == GboardPointerOwnerRegisterContract.stockRegisterCount &&
            finishIndex >= 0 && preResetIndex == finishIndex + 1 &&
            returnInstructionIndices().isNotEmpty() &&
            instructions.count { instruction ->
                instruction.methodReference()?.let(GboardVersionBindings.pointerFinish::matches) == true
            } == 1 &&
            instructions.count { instruction ->
                instruction.methodReference()?.let(GboardVersionBindings.pointerPreReset::matches) == true
            } == 1
    ) {
        "pointer-owner semantic shape drift in $definingClass->$name: " +
            "finish=$finishIndex preReset=$preResetIndex registers=${methodImplementation.registerCount}"
    }
}

private fun GboardPointerOwnerTransformationContext.requireExactSelectedLifecycleStock(
    selected: Set<GboardPointerOwnerFeature>,
) {
    if (selected.hasPointerCleanupFeature()) {
        pointerCancelMethod.requireSupportedPointerLifecycleStock(PointerLifecycleRole.CANCEL)
        pointerResetMethod.requireSupportedPointerLifecycleStock(PointerLifecycleRole.RESET)
    }
}

private enum class PointerLifecycleRole(val label: String) {
    CANCEL("pointer cancel"),
    RESET("pointer reset"),
}

private fun MutableMethod.requireSupportedPointerLifecycleStock(
    role: PointerLifecycleRole,
) {
    check(GboardVersionBindings.targetVersion == "18.8.3") {
        "Unsupported Gboard ${role.label} stock contract for ${GboardVersionBindings.targetVersion}"
    }
    requireExactPointerLifecycleShape(role)
}

private fun MutableMethod.requireExactPointerLifecycleShape(role: PointerLifecycleRole) {
    val instructions = implementation?.instructions
        ?: error("No instructions in formal ${role.label} target")
    check(accessFlags == (AccessFlags.PUBLIC.value or AccessFlags.FINAL.value)) {
        "${role.label} access drift in $definingClass->$name"
    }
    when (role) {
        PointerLifecycleRole.CANCEL -> {
            check(parameterTypes == listOf("J") && returnInstructionIndices().isNotEmpty()) {
                "Pointer cancel shape drift in $definingClass->$name"
            }
            val first = instructions.firstOrNull() as? TwoRegisterInstruction
            check(implementation!!.registerCount == 4 && instructions.size == 8 &&
                instructions[0].opcode == Opcode.IGET_OBJECT &&
                first?.registerA == 0 && first.registerB == 1 &&
                instructions[0].isFieldReference("Lqmf;->r:Lqwg;") &&
                instructions[1].opcode == Opcode.IF_EQZ &&
                instructions[2].isMethodReference("Lqwg;->a(J)V") &&
                instructions[3].isMethodReference("Lqmf;->Z()V") &&
                instructions[4].isLiteralWrite(2, 0) &&
                instructions[5].isFieldReference("Lqmf;->P:Z") &&
                instructions[6].isFieldReference("Lqmf;->R:Z") &&
                instructions[7].opcode == Opcode.RETURN_VOID) {
                "cancel timestamp/reset sequence drift"
            }
        }
        PointerLifecycleRole.RESET -> {
            val cancelIndex = instructions.indexOfFirst { instruction ->
                instruction.methodReference()?.let(GboardVersionBindings.pointerCancel::matches) == true
            }
            val preResetIndex = instructions.indexOfFirst { instruction ->
                instruction.methodReference()?.let(GboardVersionBindings.pointerPreReset::matches) == true
            }
            check(
                parameterTypes.isEmpty() && cancelIndex >= 0 &&
                    preResetIndex == cancelIndex + 1 &&
                    instructions.lastOrNull()?.opcode == Opcode.RETURN_VOID
            ) { "pointer reset shape drift in $definingClass->$name" }
        }
    }
}

private fun Set<GboardPointerOwnerFeature>.hasPointerCleanupFeature(): Boolean =
    GboardPointerOwnerFeature.ENGLISH_QWERTY in this

private fun MutableClass.validatePointerOwnerBindings(
    selected: Set<GboardPointerOwnerFeature>,
) {
    val owner = resolveExactPointerMethod(
        GboardVersionBindings.pointerOwner,
        expectedAccessFlags = AccessFlags.FINAL.value,
    )
    check(
        owner.implementation?.registerCount ==
            GboardPointerOwnerRegisterContract.stockRegisterCount
    ) { "Unexpected pointer-owner register contract" }
    check(
        GboardVersionBindings.pointerOwner.parameterTypes.firstOrNull() ==
            GboardVersionBindings.softKeyViewType.descriptor
    ) { "Pointer owner SoftKeyView binding relation drift" }

    val needsLifecycle = selected.isNotEmpty()
    if (!needsLifecycle) return
    resolveExactPointerMethod(
        GboardVersionBindings.pointerFinish,
        AccessFlags.PUBLIC.value or AccessFlags.FINAL.value,
    )
    resolveExactPointerMethod(
        GboardVersionBindings.pointerPreReset,
        AccessFlags.PRIVATE.value or AccessFlags.FINAL.value,
    )
    resolveExactPointerMethod(
        GboardVersionBindings.pointerCancel,
        AccessFlags.PUBLIC.value or AccessFlags.FINAL.value,
    )
    resolveExactPointerMethod(
        GboardVersionBindings.pointerReset,
        AccessFlags.PUBLIC.value or AccessFlags.FINAL.value,
    )
}

private fun MutableClass.resolveExactPointerMethod(
    binding: GboardMethodTarget,
    expectedAccessFlags: Int,
): MutableMethod {
    val exact = methods.filter(binding::matches)
    check(exact.size <= 1) { "Ambiguous pointer binding ${binding.reference}" }
    val target = exact.singleOrNull()
    if (target == null) {
        val nearMisses = methods.filter { method ->
            method.definingClass == binding.ownerDescriptor && method.name == binding.name
        }
        check(nearMisses.isEmpty()) {
            "Pointer binding prototype drift: expected ${binding.reference}"
        }
        error("Could not find ${binding.reference}")
    }
    check(target.accessFlags == expectedAccessFlags && target.implementation != null) {
        "Pointer binding access/implementation drift: ${binding.reference}"
    }
    return target
}

private fun Set<GboardPointerOwnerFeature>.verifyPointerOwnerRuntimeAbis() {
    val calls = flatMapTo(linkedSetOf()) { feature ->
        POINTER_RUNTIME_CALLS_BY_FEATURE.getValue(feature)
    }
    calls.forEach { expected ->
        val actual = RuntimeAbiCatalog.abi(expected.call)
        check(actual.parameters == expected.parameters && actual.returnType == expected.returnType) {
            "Pointer Runtime ABI drift for ${expected.call}: ${actual.reference}"
        }
    }
}

private data class PointerRuntimeAbiExpectation(
    val call: RuntimeCallId,
    val parameters: List<String>,
    val returnType: String,
)

private fun pointerRuntimeAbi(
    call: RuntimeCallId,
    parameters: List<String>,
    returnType: String,
) = PointerRuntimeAbiExpectation(call, parameters, returnType)

private val POINTER_RUNTIME_CALLS_BY_FEATURE = mapOf(
    GboardPointerOwnerFeature.ENGLISH_QWERTY to listOf(
        pointerRuntimeAbi(
            RuntimeCallId.ENGLISH_UPPERCASE_TOGGLE_RUNTIME_IS_ENABLED,
            emptyList(),
            "Z",
        ),
        pointerRuntimeAbi(
            RuntimeCallId.ENGLISH_UPPERCASE_TOGGLE_RUNTIME_IS_PATCHED_METADATA,
            listOf("Ljava/lang/Object;"),
            "Z",
        ),
    ),
)

private val gboardPointerOwnerComposerPatch = bytecodePatch(
    description = "Compose the admitted Gboard pointer-owner transformations in a verified order.",
) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPatchesExtensionCarrierPatch)

    execute { }

    finalize {
        val selected = GboardPointerOwnerFeatureSelections.take(this)
        if (selected.isEmpty()) return@finalize
        gboardPointerOwnerTransformation.apply(
            GboardVersionBindings.pointerOwner.ownerClass(this),
            selected,
        )
    }
}

internal fun gboardPointerOwnerFeaturePatch(
    description: String,
    spec: GboardPointerOwnerFeatureSpec,
) = bytecodePatch(description = description) {
    compatibleWith(COMPATIBILITY_GBOARD)
    dependsOn(gboardPointerOwnerComposerPatch)

    execute {
        GboardPointerOwnerFeatureSelections.add(this, spec)
    }
}

internal class GboardPointerOwnerFeatureSelectionStore<K : Any> {
    private val selectedByContext = WeakHashMap<
        K,
        MutableMap<GboardPointerOwnerFeature, GboardPointerOwnerFeatureSpec>
    >()

    @Synchronized
    fun add(context: K, spec: GboardPointerOwnerFeatureSpec) {
        val selected = selectedByContext.getOrPut(context) { linkedMapOf() }
        val existing = selected.putIfAbsent(spec.feature, spec)
        check(existing == null || existing == spec) {
            "Conflicting pointer-owner feature spec for ${spec.feature}"
        }
    }

    @Synchronized
    fun take(context: K): Collection<GboardPointerOwnerFeatureSpec> =
        selectedByContext.remove(context)?.values.orEmpty()
}

private object GboardPointerOwnerFeatureSelections {
    private val store = GboardPointerOwnerFeatureSelectionStore<BytecodePatchContext>()

    fun add(context: BytecodePatchContext, spec: GboardPointerOwnerFeatureSpec) =
        store.add(context, spec)

    fun take(context: BytecodePatchContext): Collection<GboardPointerOwnerFeatureSpec> =
        store.take(context)
}

internal class GboardPointerOwnerTransformationContext private constructor(
    val ownerClass: MutableClass,
    pointerOwnerMethod: MutableMethod,
) {
    var pointerOwnerMethod: MutableMethod = pointerOwnerMethod
        private set

    val pointerCancelMethod: MutableMethod by lazy {
        GboardVersionBindings.pointerCancel.resolve(ownerClass)
    }
    val pointerResetMethod: MutableMethod by lazy {
        GboardVersionBindings.pointerReset.resolve(ownerClass)
    }

    fun replacePointerOwnerMethod(replacement: MutableMethod) {
        if (replacement === pointerOwnerMethod) return
        check(ownerClass.methods.remove(pointerOwnerMethod) && ownerClass.methods.add(replacement)) {
            "Could not replace expanded pointer owner method"
        }
        pointerOwnerMethod = replacement
    }

    companion object {
        fun from(ownerClass: MutableClass): GboardPointerOwnerTransformationContext =
            GboardPointerOwnerTransformationContext(
                ownerClass = ownerClass,
                pointerOwnerMethod = GboardVersionBindings.pointerOwner.resolve(ownerClass),
            )
    }
}

private fun GboardPointerOwnerTransformationContext.hasAnyTransformationState(): Boolean =
    ownerClass.fields.any { field -> field.name == ENGLISH_ANCHOR_FIELD_NAME } ||
        ownerClass.methods.any { method -> method.name in ENGLISH_HELPER_METHOD_NAMES } ||
        ownerClass.methods.any { method ->
            ALL_TRANSFORMATION_CALLS.any { descriptor -> method.countCalls(descriptor) > 0 }
        }

private fun GboardPointerOwnerTransformationContext.verifyCompleteTransformation(
    selected: Set<GboardPointerOwnerFeature>,
) {
    check(
        pointerOwnerMethod.implementation?.registerCount ==
            GboardPointerOwnerRegisterContract.stockRegisterCount
    ) {
        "Incomplete Gboard pointer-owner transformation: unexpected register count"
    }
    val hasEnglish = GboardPointerOwnerFeature.ENGLISH_QWERTY in selected
    val expectedEnglishMemberCount = if (hasEnglish) 1 else 0
    check(ownerClass.fields.count { field -> field.name == ENGLISH_ANCHOR_FIELD_NAME } ==
        expectedEnglishMemberCount &&
        ownerClass.fields.count { field ->
            field.name == ENGLISH_ANCHOR_FIELD_NAME &&
                field.type == SOFT_KEY_VIEW_TYPE &&
                field.accessFlags == AccessFlags.PRIVATE.value
        } == expectedEnglishMemberCount) {
        "Incomplete Gboard pointer-owner transformation: English anchor field"
    }
    ENGLISH_HELPER_METHODS.forEach { helper ->
        val matching = ownerClass.methods.filter { method ->
            method.name == helper.name &&
                method.parameterTypes == helper.parameterTypes &&
                method.returnType == helper.returnType
        }
        check(ownerClass.methods.count { method -> method.name == helper.name } ==
            expectedEnglishMemberCount && matching.size == expectedEnglishMemberCount) {
            "Incomplete Gboard pointer-owner transformation: English helper ${helper.name}"
        }
        if (hasEnglish) {
            val method = matching.single()
            check(method.accessFlags == helper.accessFlags) {
                "Malformed Gboard English helper access flags: ${helper.name}"
            }
            val actual = method.gboardStructuralFingerprint()
            check(actual == helper.fingerprint) {
                "Malformed Gboard English helper implementation: ${helper.name}: " +
                    "$actual != ${helper.fingerprint}"
            }
        }
    }
    verifyPointerOwnerCalls(selected)
    verifyCleanupCalls(selected)
    pointerOwnerMethod.requireExactPatchedPointerOwnerFingerprint()
}

private fun MutableMethod.requireExactPatchedPointerOwnerFingerprint() {
    check(GboardVersionBindings.targetVersion == "18.8.3") {
        "Unsupported patched pointer-owner contract for ${GboardVersionBindings.targetVersion}"
    }
    // Exact descriptors, semantic stock checks, selected call order, and
    // register invariants are verified before this point.
}

private fun GboardPointerOwnerTransformationContext.verifyPointerOwnerCalls(
    selected: Set<GboardPointerOwnerFeature>,
) {
    val ownerCalls = pointerOwnerMethod.transformationCallIndices()
    val expectedCallCounts = mapOf(
        ENGLISH_OWNER_CALL to if (GboardPointerOwnerFeature.ENGLISH_QWERTY in selected) 1 else 0,
    )
    expectedCallCounts.forEach { (descriptor, count) ->
        check(ownerCalls.count { (_, actual) -> actual == descriptor } == count) {
            "Malformed Gboard pointer-owner call count for ${descriptor.render()}"
        }
    }
    val rIndex = GboardVersionBindings.pointerFinish.let { binding ->
        pointerOwnerMethod.indexOfFirstMethodCall(
            binding.ownerDescriptor,
            binding.name,
            binding.returnType,
            binding.parameterTypes,
        )
    }
    val acIndex = GboardVersionBindings.pointerPreReset.let { binding ->
        pointerOwnerMethod.indexOfFirstMethodCall(
            binding.ownerDescriptor,
            binding.name,
            binding.returnType,
            binding.parameterTypes,
        )
    }
    check(rIndex >= 0 && acIndex > rIndex) { "Malformed Gboard pointer-owner anchors" }
    val englishIndex = ownerCalls.singleIndexOrNull(ENGLISH_OWNER_CALL)
    check(englishIndex == null || englishIndex < rIndex)
    listOfNotNull(englishIndex).forEach { index ->
        val invoke = pointerOwnerMethod.implementation!!.instructions[index] as FiveRegisterInstruction
        val expected = listOf(14, 15, 0, 1)
        val expectedOpcode = Opcode.INVOKE_DIRECT
        check(
            pointerOwnerMethod.implementation!!.instructions[index].opcode == expectedOpcode &&
                invoke.registers() == expected
        ) { "Malformed pointer-owner opcode or register wiring" }
    }
}

private fun GboardPointerOwnerTransformationContext.verifyCleanupCalls(
    selected: Set<GboardPointerOwnerFeature>,
) {
    val hasEnglish = GboardPointerOwnerFeature.ENGLISH_QWERTY in selected
    val allMethods = ownerClass.methods
    mapOf(
        ENGLISH_CLEAR_CALL to hasEnglish,
    ).forEach { (descriptor, enabled) ->
        check(allMethods.sumOf { method -> method.countCalls(descriptor) } == if (enabled) 2 else 0)
    }
    if (!hasEnglish) return

    val expectedCancelEntry = selected.expectedPointerCancelEntryCalls()
    val expectedCancelOrder = expectedCancelEntry
    val expectedResetOrder = selected.expectedPointerResetEntryCalls()
    pointerCancelMethod.verifyEntryCalls(expectedCancelEntry)
    pointerResetMethod.verifyEntryCalls(expectedResetOrder)
    check(pointerCancelMethod.transformationCallIndices().map { it.second } == expectedCancelOrder)
    check(pointerResetMethod.transformationCallIndices().map { it.second } == expectedResetOrder)
}

private fun Set<GboardPointerOwnerFeature>.expectedPointerCancelEntryCalls(): List<MethodCall> =
    buildList {
        if (GboardPointerOwnerFeature.ENGLISH_QWERTY in this@expectedPointerCancelEntryCalls) {
            add(ENGLISH_CLEAR_CALL)
        }
    }

private fun Set<GboardPointerOwnerFeature>.expectedPointerResetEntryCalls(): List<MethodCall> =
    buildList {
        if (GboardPointerOwnerFeature.ENGLISH_QWERTY in this@expectedPointerResetEntryCalls) {
            add(ENGLISH_CLEAR_CALL)
        }
    }

private fun GboardPointerOwnerTransformationContext.verifyExactNormalizedLifecycleState(
    selected: Set<GboardPointerOwnerFeature>,
) {
    if (!selected.hasPointerCleanupFeature()) return

    val normalizedOwner = MutableClass(ownerClass)
    val normalized = GboardPointerOwnerTransformationContext.from(normalizedOwner)
    normalized.pointerCancelMethod.removeEntryCalls(
        selected.expectedPointerCancelEntryCalls(),
    )
    normalized.pointerResetMethod.removeEntryCalls(
        selected.expectedPointerResetEntryCalls(),
    )
    val normalizedLifecycle = listOf(
        normalized.pointerCancelMethod,
        normalized.pointerResetMethod,
    )
    check(normalizedLifecycle.all { method -> method.transformationCallIndices().isEmpty() }) {
        "Extraneous Pointer-family call after lifecycle normalization"
    }
    normalized.requireExactSelectedLifecycleStock(selected)
}

private fun MutableMethod.verifyEntryCalls(expected: List<MethodCall>) {
    val instructions = implementation!!.instructions
    val receiver = receiverRegister()
    check(expected.withIndex().all { (index, descriptor) ->
        instructions.getOrNull(index).isExactPointerManagedInvoke(descriptor, receiver)
    }) { "Malformed entry cleanup placement in $definingClass->$name" }
}

private fun MutableMethod.removeEntryCalls(expected: List<MethodCall>) {
    val receiver = receiverRegister()
    expected.forEach { descriptor ->
        check(
            implementation!!.instructions.firstOrNull()
                .isExactPointerManagedInvoke(descriptor, receiver),
        ) { "Malformed entry cleanup ${descriptor.render()} before normalization" }
        implementation!!.removeInstruction(0)
    }
}

private fun MutableMethod.receiverRegister(): Int {
    val parameterWords = parameterTypes.sumOf { type -> if (type == "J" || type == "D") 2 else 1 }
    return implementation!!.registerCount - parameterWords - 1
}

private fun com.android.tools.smali.dexlib2.iface.instruction.Instruction?
    .isExactPointerManagedInvoke(descriptor: MethodCall, receiverRegister: Int): Boolean {
    val invoke = this as? FiveRegisterInstruction ?: return false
    return opcode == Opcode.INVOKE_DIRECT &&
        invoke.registerCount == 1 &&
        invoke.registerC == receiverRegister &&
        methodReference()?.matches(descriptor) == true
}

private fun MutableMethod.countCalls(descriptor: MethodCall): Int =
    implementation?.instructions.orEmpty().count { instruction ->
        instruction.methodReference()?.matches(descriptor) == true
    }

private fun MutableMethod.transformationCallIndices(): List<Pair<Int, MethodCall>> =
    implementation?.instructions.orEmpty().mapIndexedNotNull { index, instruction ->
        val reference = instruction.methodReference() ?: return@mapIndexedNotNull null
        val descriptor = ALL_TRANSFORMATION_CALLS.firstOrNull(reference::matches)
            ?: return@mapIndexedNotNull null
        index to descriptor
    }

private fun List<Pair<Int, MethodCall>>.singleIndexOrNull(descriptor: MethodCall): Int? =
    singleOrNull { (_, actual) -> actual == descriptor }?.first

private fun com.android.tools.smali.dexlib2.iface.instruction.Instruction?.methodReference(): MethodReference? =
    (this as? ReferenceInstruction)?.reference as? MethodReference

private fun FiveRegisterInstruction.registers(): List<Int> =
    listOf(registerC, registerD, registerE, registerF, registerG).take(registerCount)

private const val ENGLISH_ANCHOR_FIELD_NAME = "jasondevEnglishAnchorKey"
private val SOFT_KEY_VIEW_TYPE: String
    get() = GboardVersionBindings.softKeyViewType.descriptor
private data class HelperDescriptor(
    val name: String,
    val parameterTypes: List<String>,
    val returnType: String,
    val accessFlags: Int,
    val fingerprint: String,
)
private val ENGLISH_HELPER_METHODS by lazy { setOf(
    HelperDescriptor(
        "jasondevShouldSuppressEnglishRetarget",
        listOf(SOFT_KEY_VIEW_TYPE, "F", "F"),
        "Z",
        AccessFlags.PRIVATE.value or AccessFlags.FINAL.value,
        "4e0d9081584387a20252d5c3d74171ef3589fc4ba133eabb29549735f6e778b6",
    ),
    HelperDescriptor(
        "jasondevClearEnglishAnchor",
        emptyList(),
        "V",
        AccessFlags.PRIVATE.value or AccessFlags.FINAL.value,
        "9b3493d9c26d5d59d10a1e19e2cf3c4eab998c2bae77720dfd09255a9f5f3621",
    ),
) }
private val ENGLISH_HELPER_METHOD_NAMES by lazy {
    ENGLISH_HELPER_METHODS.mapTo(mutableSetOf()) { it.name }
}

private data class MethodCall(
    val definingClass: String,
    val name: String,
    val parameterTypes: List<String>,
    val returnType: String,
) {
    fun render(): String = "$definingClass->$name(${parameterTypes.joinToString("")})$returnType"
}

private fun MethodReference.matches(call: MethodCall): Boolean =
    definingClass == call.definingClass &&
        name == call.name &&
        parameterTypes == call.parameterTypes &&
        returnType == call.returnType

private val ENGLISH_OWNER_CALL by lazy { MethodCall(
    GboardVersionBindings.pointerOwner.ownerDescriptor,
    "jasondevShouldSuppressEnglishRetarget",
    listOf(SOFT_KEY_VIEW_TYPE, "F", "F"),
    "Z",
)}
private val ENGLISH_CLEAR_CALL by lazy { MethodCall(
    GboardVersionBindings.pointerOwner.ownerDescriptor,
    "jasondevClearEnglishAnchor",
    emptyList(),
    "V",
)}
private val ALL_TRANSFORMATION_CALLS by lazy { listOf(
    ENGLISH_OWNER_CALL,
    ENGLISH_CLEAR_CALL,
)}
