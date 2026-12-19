/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import java.lang.reflect.Field;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/**
 * Blocking continuation used to call Muzo's suspend functions (the
 * artist/collection fetch lambdas and the download enqueue) from a
 * plain background thread in the extension.
 *
 * Muzo's suspend entry points are typed to ContinuationImpl in the
 * 9.0.0 dex (for example jd1.a(List, vc1, ContinuationImpl)), so a
 * plain Continuation proxy cannot be passed; a real ContinuationImpl
 * subclass is required. When the suspend call finishes, the coroutine
 * machinery calls invokeSuspend here with the result (or with the
 * obfuscated Result.Failure wrapper, qr4 in 9.0.0), which releases
 * the waiting thread.
 */
public final class MuzoContinuation extends ContinuationImpl {

    private static final long TIMEOUT_MS = 180_000L;

    private final CountDownLatch latch = new CountDownLatch(1);
    private volatile Object result;
    private volatile boolean completed;

    public MuzoContinuation() {
        super(null);
    }

    @Override
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override
    public Object invokeSuspend(Object result) {
        this.result = result;
        this.completed = true;
        latch.countDown();
        return result;
    }

    /**
     * Waits for a suspend call started with this continuation.
     * directResult is what the initial invokeSuspend call returned:
     * anything other than COROUTINE_SUSPENDED is already the result.
     */
    public Object awaitResult(Object directResult) throws Exception {
        Object value = directResult;
        if (value == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            if (!completed && !latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS)) {
                throw new IllegalStateException("Muzo suspend call timed out");
            }
            value = result;
        }
        throwIfFailure(value);
        return value;
    }

    private static void throwIfFailure(Object value) throws Exception {
        // kotlin.Result.Failure is obfuscated to qr4 in Muzo 9.0.0,
        // with the throwable in field e.
        if (value != null && "qr4".equals(value.getClass().getName())) {
            Field field = value.getClass().getDeclaredField("e");
            field.setAccessible(true);
            Object cause = field.get(value);
            if (cause instanceof Exception) throw (Exception) cause;
            if (cause instanceof Throwable) throw new Exception((Throwable) cause);
            throw new IllegalStateException("Muzo suspend call failed");
        }
    }
}
