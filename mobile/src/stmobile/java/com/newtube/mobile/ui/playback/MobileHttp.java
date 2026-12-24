package com.newtube.mobile.ui.playback;

import com.liskovsoft.sharedutils.okhttp.OkHttpManager;

import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

final class MobileHttp {
    static final MediaType JSON = MediaType.get("application/json");
    private static OkHttpClient sClient;

    private MobileHttp() {
    }

    static String body(Request request) throws IOException {
        try (Response response = client().newCall(request).execute()) {
            ResponseBody body = response.body();
            if (!response.isSuccessful() || body == null) {
                throw new IOException("HTTP " + response.code());
            }
            return body.string();
        }
    }

    static synchronized OkHttpClient client() {
        if (sClient == null) {
            OkHttpClient.Builder builder = OkHttpManager.instance().getClient().newBuilder();
            builder.interceptors().clear();
            sClient = builder.build();
        }
        return sClient;
    }
}
