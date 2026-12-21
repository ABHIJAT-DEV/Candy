package dev.jason.gboardpatches.patches.gboard.features.bluetoothmicrophone

import dev.jason.gboardpatches.patches.gboard.shared.GboardFlagFamilyFeature
import dev.jason.gboardpatches.patches.gboard.shared.gboardFlagFamilyFeaturePatch

internal val gboardBluetoothMicrophoneFlagValuePatch = gboardFlagFamilyFeaturePatch(
    description = "Apply the Bluetooth microphone exact flag policy after the approved rollout flag getter.",
    feature = GboardFlagFamilyFeature.USE_BLUETOOTH_MICROPHONE,
)
