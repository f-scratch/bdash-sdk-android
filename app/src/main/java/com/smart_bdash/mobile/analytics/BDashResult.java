package com.smart_bdash.mobile.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/**
 * <pre>
 * 例外をスローしないメソッドの受付結果
 * 通知ON/OFF同期の結果は、従来どおり NotificationStateListener で通知される
 * </pre>
 */
public final class BDashResult {

    /**
     * 受付結果の種別
     */
    public enum Status {
        /** 受付済み */
        ACCEPTED,
        /** 通知ON/OFFの同期中 */
        BUSY,
        /** トークンが内部保持されていない */
        TOKEN_NOT_STORED,
        /** SDK が初期化されていない */
        NOT_INITIALIZED,
        /** 引数が不正(null など) */
        INVALID_ARGUMENT,
        /** SDK 内部でのエラー */
        INTERNAL_ERROR
    }

    private final Status status;
    private final String message;
    private final Throwable cause;

    private BDashResult(Status status, String message, Throwable cause) {
        this.status = status;
        this.message = message;
        this.cause = cause;
    }

    // 以降、SDK 内部用
    @RestrictTo(RestrictTo.Scope.LIBRARY)
    @NonNull
    public static BDashResult of(@NonNull Status status) {
        return new BDashResult(status, null, null);
    }

    @RestrictTo(RestrictTo.Scope.LIBRARY)
    @NonNull
    public static BDashResult invalidArgument(@NonNull String message) {
        return new BDashResult(Status.INVALID_ARGUMENT, message, null);
    }

    @RestrictTo(RestrictTo.Scope.LIBRARY)
    @NonNull
    public static BDashResult internalError(@Nullable Throwable cause) {
        return new BDashResult(Status.INTERNAL_ERROR, cause != null ? cause.toString() : null, cause);
    }

    /**
     * 受付結果の種別を返す
     * @return
     */
    @NonNull
    public Status getStatus() {
        return status;
    }

    /**
     * 受付済みかを返す
     * @return true: 受付済み
     */
    public boolean isAccepted() {
        return status == Status.ACCEPTED;
    }

    /**
     * 受付できなかった理由を返す(INVALID_ARGUMENT / INTERNAL_ERROR のみ)
     * @return
     */
    @Nullable
    public String getMessage() {
        return message;
    }

    /**
     * INTERNAL_ERROR の原因の例外を返す
     * @return
     */
    @Nullable
    public Throwable getCause() {
        return cause;
    }

    @NonNull
    @Override
    public String toString() {
        return "BDashResult{status=" + status
                + (message != null ? ", message=" + message : "") + "}";
    }
}
