package com.loteriaapi.sdk;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Internal HTTP client for making API requests
 */
class HttpClient {
    private final OkHttpClient client;
    private final String baseUrl;
    private final String apiKey;
    private final Gson gson;

    HttpClient(String apiKey, String baseUrl, int timeout) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl.replaceAll("/$", "");
        this.gson = new Gson();

        this.client = new OkHttpClient.Builder()
                .connectTimeout(timeout, TimeUnit.SECONDS)
                .readTimeout(timeout, TimeUnit.SECONDS)
                .writeTimeout(timeout, TimeUnit.SECONDS)
                .build();
    }

    /**
     * Make a GET request to the API
     */
    Map<String, Object> get(String path, Map<String, Object> params) throws LoteriaApiException {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(baseUrl + path).newBuilder();

        if (params != null) {
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    String stringValue;
                    if (value instanceof List) {
                        stringValue = ((List<?>) value).stream()
                                .map(Object::toString)
                                .collect(Collectors.joining(","));
                    } else {
                        stringValue = value.toString();
                    }
                    urlBuilder.addQueryParameter(entry.getKey(), stringValue);
                }
            }
        }

        Request request = new Request.Builder()
                .url(urlBuilder.build())
                .header("X-API-Key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            String responseBody = response.body() != null ? response.body().string() : "{}";
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            Map<String, Object> data = gson.fromJson(responseBody, type);

            if (!response.isSuccessful()) {
                @SuppressWarnings("unchecked")
                Map<String, Object> error = (Map<String, Object>) data.get("error");
                if (error != null) {
                    String message = (String) error.getOrDefault("message", "Unknown error");
                    String code = (String) error.getOrDefault("code", "UNKNOWN_ERROR");
                    int statusCode = ((Number) error.getOrDefault("statusCode", response.code())).intValue();
                    @SuppressWarnings("unchecked")
                    Map<String, Object> details = (Map<String, Object>) error.get("details");
                    throw new LoteriaApiException(message, code, statusCode, details);
                }
                throw new LoteriaApiException("Unknown error", "UNKNOWN_ERROR", response.code());
            }

            return data;
        } catch (IOException e) {
            throw new LoteriaApiException("Network error", "NETWORK_ERROR", 0,
                    Map.of("originalError", e.getMessage()));
        }
    }

    Map<String, Object> get(String path) throws LoteriaApiException {
        return get(path, null);
    }
}
