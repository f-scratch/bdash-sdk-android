package com.smart_bdash.mobile.analytics.notification;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/**
 * <pre>
 * 通知ON/OFFのサーバー同期に失敗したときの詳細
 * NotificationStateListener.onError(ERROR_CONNECT, exception) の exception に渡される
 * 従来の BDashNativeSyncException を継承しているため、既存の判定はそのまま使える
 * </pre>
 */
public class BDashSyncException extends BDashNativeSyncException {

    /**
     * 同期失敗の種別
     */
    public enum ErrorType {
        /** ネットワークに接続されていない */
        NETWORK_UNAVAILABLE,
        /** 接続または読み込みのタイムアウト */
        TIMEOUT,
        /** サーバーが 200 以外のステータスを返した */
        HTTP_ERROR,
        /** 上記以外 */
        UNKNOWN
    }

    /** HTTP ステータスがない場合の値 */
    public static final int NO_HTTP_STATUS = -1;

    private final ErrorType errorType;
    private final int httpStatus;

    @RestrictTo(RestrictTo.Scope.LIBRARY)
    public BDashSyncException(@NonNull ErrorType errorType, int httpStatus,
                              @Nullable Throwable cause) {
        super(createMessage(errorType, httpStatus));
        this.errorType = errorType;
        this.httpStatus = httpStatus;
        if (cause != null) {
            initCause(cause);
        }
    }

    /**
     * 同期失敗の種別を返す
     * @return
     */
    @NonNull
    public ErrorType getErrorType() {
        return errorType;
    }

    /**
     * HTTP ステータスを返す(HTTP_ERROR のみ)
     * @return ステータスがない場合は NO_HTTP_STATUS
     */
    public int getHttpStatus() {
        return httpStatus;
    }

    @NonNull
    @Override
    public String toString() {
        String text = super.toString();
        if (getCause() != null) {
            text += " (cause: " + getCause() + ")";
        }
        return text;
    }

    private static String createMessage(ErrorType errorType, int httpStatus) {
        String message = "token sync error. type=" + errorType;
        if (httpStatus != NO_HTTP_STATUS) {
            message += ", status=" + httpStatus;
        }
        return message;
    }
}
