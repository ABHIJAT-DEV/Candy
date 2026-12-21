/**
 * PixelBoard - Gboard Enhancement Mod
 *
 * Maintained and customized by Akshay Kadam (@Akshayykadam)
 * Repository: https://github.com/Akshayykadam/PixelBoard
 * Licensed under the GNU General Public License v3.0 (GPLv3)
 */
package com.akshaykadam.pixelboard.extension.websearch;

import android.content.Context;
import android.util.Log;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.akshaykadam.pixelboard.extension.R;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;

public final class GboardFloatingWebSearchAccessPointContribution {
    public static final GboardFloatingWebSearchAccessPointContribution INSTANCE =
            new GboardFloatingWebSearchAccessPointContribution();
    public static final String TOKEN = "web_search";
    static final int GOOGLE_G_DRAWABLE_ID = 0x7f08046d;
    static final String ENGLISH_LABEL = "Web Search";

    private static volatile Handles handles;

    private GboardFloatingWebSearchAccessPointContribution() {
    }

    public Object extendOrderCatalog(Context context, Object original) {
        try {
            if (!GboardFloatingWebSearchRuntime.isEnabled(context)
                    || !(original instanceof Set<?> collection)) {
                return original;
            }
            // Catalog class: aucu on 18.8.4-beta, xaf on 18.8.3. The copy
            // method keeps the name n(Collection) on both.
            Class<?> immutableCollection = null;
            for (String catalogName : new String[]{"aucu", "xaf"}) {
                try {
                    Class<?> candidate = Class.forName(
                            catalogName, false, original.getClass().getClassLoader());
                    if (candidate.isInstance(original)) {
                        immutableCollection = candidate;
                        break;
                    }
                } catch (Throwable ignoredCandidate) {
                }
            }
            if (immutableCollection == null) return original;
            List<String> values = copyStrings(collection);
            if (values.size() != collection.size() || values.contains(TOKEN)) return original;
            values.add(TOKEN);
            Method copy = immutableCollection.getDeclaredMethod("n", Collection.class);
            if (copy.getReturnType() != immutableCollection
                    || !Modifier.isStatic(copy.getModifiers())) return original;
            copy.setAccessible(true);
            return copy.invoke(null, values);
        } catch (Throwable ignored) {
            return original;
        }
    }

    /**
     * Registers the Web Search descriptor. Returns true only when the
     * register call completed; false means the caller should retry later.
     * On 18.8.4-beta the hook fires mid-controller-constructor, before the
     * register receiver's back-reference to the controller is assigned, and
     * the stock register method dereferences it (NPE) — that first attempt
     * must be reported as failed so the deferred retry actually runs.
     */
    public boolean register(Object controller, Context context) {
        try {
            if (controller == null || context == null
                    || !GboardFloatingWebSearchRuntime.isEnabled(context)) {
                return true;
            }
            if (!isGoogleIcon(context)) return true;
            Context application = context.getApplicationContext();
            Context safeContext = application != null ? application : context;
            Handles active = handles(controller.getClass().getClassLoader());
            if (!active.controllerClass.isInstance(controller)) return true;
            Object registerTarget = active.registerTarget(controller);
            if (registerTarget == null) return false;
            if (active.registerBackReferenceField != null
                    && active.registerBackReferenceField.get(registerTarget) == null) {
                return false;
            }
            Object builder = active.descriptorBuilderFactory.invoke(null);
            active.builderTokenMethod.invoke(builder, TOKEN);
            active.builderIconResourceMethod.invoke(builder, GOOGLE_G_DRAWABLE_ID);
            Field labelField = active.builderLabelTextField;
            if (labelField == null) {
                // Beta builder is abstract (aads); the label String lives on
                // the concrete builder instance (aaep.d).
                labelField = builder.getClass().getDeclaredField("d");
                labelField.setAccessible(true);
            }
            labelField.set(builder, label(safeContext));
            active.builderRunnableMethod.invoke(builder, new OpenAction(safeContext));
            Object descriptor = active.builderBuildMethod.invoke(builder);
            active.controllerRegisterMethod.invoke(registerTarget, descriptor, false);
            return true;
        } catch (Throwable failure) {
            // A synthetic Access Point must fail closed, but visibly: a
            // silent swallow hid the beta mid-constructor NPE for a release.
            try {
                Log.w("GboardPatches", "Floating Web Search registration failed", failure);
            } catch (Throwable ignored) {
            }
            return false;
        }
    }

    /** Access Menu label in the patches settings language; English when none is packaged. */
    static String label(Context context) {
        return GboardSettingsText.packagedOrDefault(context,
                R.string.gboard_patches_floating_web_search_ap_label, ENGLISH_LABEL);
    }

    private static boolean isGoogleIcon(Context context) {
        if (!"drawable".equals(context.getResources().getResourceTypeName(GOOGLE_G_DRAWABLE_ID))) {
            return false;
        }
        String name = context.getResources().getResourceEntryName(GOOGLE_G_DRAWABLE_ID);
        return "APKTOOL_RENAMED_0x7f08046d".equals(name)
                || "drawable_0x7f08046d".equals(name);
    }

    static List<String> copyStrings(Collection<?> values) {
        List<String> result = new ArrayList<>();
        if (values != null) {
            for (Object value : values) {
                if (value instanceof String stringValue && !result.contains(stringValue)) {
                    result.add(stringValue);
                }
            }
        }
        return result;
    }

    private static Handles handles(ClassLoader classLoader) throws Throwable {
        Handles current = handles;
        if (current != null && current.classLoader == classLoader) {
            return current;
        }
        synchronized (GboardFloatingWebSearchAccessPointContribution.class) {
            current = handles;
            if (current == null || current.classLoader != classLoader) {
                current = Handles.resolve(classLoader);
                handles = current;
            }
            return current;
        }
    }

    private static final class OpenAction implements Runnable {
        private final WeakReference<Context> contextReference;

        OpenAction(Context context) {
            contextReference = new WeakReference<>(context);
        }

        @Override
        public void run() {
            Context context = null;
            try {
                context = contextReference.get();
                GboardFloatingWebSearchRuntime.open(context);
            } catch (Throwable ignored) {
                GboardFloatingWebSearchRuntime.showUnavailable(context);
            }
        }
    }

    private static final class Handles {
        final ClassLoader classLoader;
        final Class<?> controllerClass;
        final Method descriptorBuilderFactory;
        final Method builderTokenMethod;
        final Method builderRunnableMethod;
        final Method builderBuildMethod;
        final Method builderIconResourceMethod;
        final Field builderLabelTextField;
        final Method controllerRegisterMethod;
        // Beta only: field chain from the controller (aaig) to the register
        // receiver (aajn): aaig.j:aajf, then aajf.b:aajn. Null on stock,
        // where the controller itself receives the register call.
        final Field registerChainFirst;
        final Field registerChainSecond;
        // Beta only: aajn.g:aaig back-reference, assigned after the
        // controller constructor returns; register dereferences it.
        final Field registerBackReferenceField;

        Handles(ClassLoader classLoader, Class<?> controllerClass, Method descriptorBuilderFactory,
                Method builderTokenMethod, Method builderRunnableMethod,
                Method builderBuildMethod, Method builderIconResourceMethod,
                Field builderLabelTextField,
                Method controllerRegisterMethod) {
            this(classLoader, controllerClass, descriptorBuilderFactory, builderTokenMethod,
                    builderRunnableMethod, builderBuildMethod, builderIconResourceMethod,
                    builderLabelTextField, controllerRegisterMethod, null, null, null);
        }

        Handles(ClassLoader classLoader, Class<?> controllerClass, Method descriptorBuilderFactory,
                Method builderTokenMethod, Method builderRunnableMethod,
                Method builderBuildMethod, Method builderIconResourceMethod,
                Field builderLabelTextField,
                Method controllerRegisterMethod,
                Field registerChainFirst, Field registerChainSecond,
                Field registerBackReferenceField) {
            this.classLoader = classLoader;
            this.controllerClass = controllerClass;
            this.descriptorBuilderFactory = descriptorBuilderFactory;
            this.builderTokenMethod = builderTokenMethod;
            this.builderRunnableMethod = builderRunnableMethod;
            this.builderBuildMethod = builderBuildMethod;
            this.builderIconResourceMethod = builderIconResourceMethod;
            this.builderLabelTextField = builderLabelTextField;
            this.controllerRegisterMethod = controllerRegisterMethod;
            this.registerChainFirst = registerChainFirst;
            this.registerChainSecond = registerChainSecond;
            this.registerBackReferenceField = registerBackReferenceField;
        }

        Object registerTarget(Object controller) throws Throwable {
            if (registerChainFirst == null) return controller;
            Object first = registerChainFirst.get(controller);
            if (first == null || registerChainSecond == null) return null;
            return registerChainSecond.get(first);
        }

        static Handles resolve(ClassLoader classLoader) throws Throwable {
            try {
                return resolve1884(classLoader);
            } catch (Throwable betaFailure) {
                // Fall through to the 18.8.3 shapes below.
            }
            Class<?> descriptor = Class.forName("mvd", false, classLoader);
            Class<?> builder = Class.forName("muy", false, classLoader);
            Class<?> controller = Class.forName("myf", false, classLoader);
            Method descriptorBuilderFactory = method(descriptor, "c", builder, true);
            Method builderTokenMethod = method(builder, "l", void.class, false, String.class);
            Method builderRunnableMethod = method(builder, "q", void.class, false, Runnable.class);
            Method builderBuildMethod = method(builder, "a", descriptor, false);
            Method builderIconResourceMethod = method(builder, "i", void.class, false, int.class);
            Field builderLabelTextField = builder.getDeclaredField("d");
            if (builderLabelTextField.getType() != String.class
                    || Modifier.isStatic(builderLabelTextField.getModifiers())) {
                throw new NoSuchFieldException("mtm.d:String");
            }
            Method controllerRegisterMethod = method(
                    controller, "g", void.class, false, descriptor, boolean.class);
            builderLabelTextField.setAccessible(true);
            return new Handles(classLoader, controller, descriptorBuilderFactory, builderTokenMethod,
                    builderRunnableMethod, builderBuildMethod, builderIconResourceMethod,
                    builderLabelTextField, controllerRegisterMethod);
        }

        /**
         * Gboard 18.8.4-beta shapes: descriptor aadx (factory m()aads, which
         * pre-sets every required AutoValue bit), abstract builder aads with
         * token q(String), icon l(int), runnable v(Runnable), build b()aadx;
         * label String on concrete builder aaep.d; register aajn.g(aadx, Z),
         * reached from controller aaig via j:aajf then b:aajn.
         */
        private static Handles resolve1884(ClassLoader classLoader) throws Throwable {
            Class<?> descriptor = Class.forName("aadx", false, classLoader);
            Class<?> builder = Class.forName("aads", false, classLoader);
            Class<?> controller = Class.forName("aaig", false, classLoader);
            Class<?> registerOwner = Class.forName("aajn", false, classLoader);
            Method descriptorBuilderFactory = method(descriptor, "m", builder, true);
            Method builderTokenMethod = method(builder, "q", void.class, false, String.class);
            Method builderRunnableMethod = method(builder, "v", void.class, false, Runnable.class);
            Method builderBuildMethod = method(builder, "b", descriptor, false);
            Method builderIconResourceMethod = method(builder, "l", void.class, false, int.class);
            Method controllerRegisterMethod = method(
                    registerOwner, "g", void.class, false, descriptor, boolean.class);
            Field chainFirst = controller.getDeclaredField("j");
            Field chainSecond = chainFirst.getType().getDeclaredField("b");
            if (chainSecond.getType() != registerOwner) {
                throw new NoSuchFieldException("aajf.b:aajn");
            }
            chainFirst.setAccessible(true);
            chainSecond.setAccessible(true);
            Field backReference = registerOwner.getDeclaredField("g");
            if (backReference.getType() != controller) {
                throw new NoSuchFieldException("aajn.g:aaig");
            }
            backReference.setAccessible(true);
            return new Handles(classLoader, controller, descriptorBuilderFactory, builderTokenMethod,
                    builderRunnableMethod, builderBuildMethod, builderIconResourceMethod,
                    null, controllerRegisterMethod, chainFirst, chainSecond, backReference);
        }

        private static Method method(Class<?> owner, String name, Class<?> result,
                boolean isStatic, Class<?>... parameters) throws ReflectiveOperationException {
            Method method = owner.getDeclaredMethod(name, parameters);
            if (method.getReturnType() != result
                    || Modifier.isStatic(method.getModifiers()) != isStatic) {
                throw new NoSuchMethodException(owner.getName() + "." + name);
            }
            method.setAccessible(true);
            return method;
        }
    }
}
