/*
 * Copyright (C) 2026 piko <https://github.com/crimera/piko>
 *
 * See the included NOTICE file for GPLv3 §7(b) terms that apply to this code.
 */

package app.morphe.extension.muzo;

import android.util.Log;

import java.lang.reflect.Field;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import kotlin.coroutines.Continuation;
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
 * subclass is required.
 *
 * The completion passed to super must be non-null: in the 9.0.0 dex,
 * BaseContinuationImpl.resumeWith (public final) dereferences
 * completion before calling invokeSuspend, so super(null) NPEs on
 * the first real suspension and the waiting thread never releases
 * (artist download enqueued one group, then hung for the full
 * timeout and aborted). The sink completion records the final
 * result the resume loop forwards to it.
 */
public final class MuzoContinuation extends ContinuationImpl {

    private static final String TAG = "MuzoArtistDownload";
    private static final long TIMEOUT_MS = 180_000L;

    private static final class Sink implements Continuation<Object> {
        final CountDownLatch latch = new CountDownLatch(1);
        volatile Object result;
        volatile boolean completed;

        @Override
        public CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override
        public void resumeWith(Object result) {
            this.result = result;
            this.completed = true;
            latch.countDown();
        }
    }

    private final Sink sink;

    public MuzoContinuation() {
        this(new Sink());
    }

    private MuzoContinuation(Sink sink) {
        super(sink);
        this.sink = sink;
    }

    @Override
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override
    public Object invokeSuspend(Object result) {
        // The resume loop forwards this return value to
        // sink.resumeWith, which records it and releases awaitResult.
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
            if (!sink.completed
                    && !sink.latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS)) {
                Log.w(TAG, "Muzo suspend call timed out after "
                        + TIMEOUT_MS + "ms");
                throw new IllegalStateException(
                        "Muzo suspend call timed out");
            }
            value = sink.result;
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
