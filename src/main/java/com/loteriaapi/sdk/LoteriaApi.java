package com.loteriaapi.sdk;

import com.loteriaapi.sdk.resources.Draws;
import com.loteriaapi.sdk.resources.Results;

/**
 * Loteria API Client
 *
 * <p>Official Java SDK for Loteria API</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * LoteriaApi api = new LoteriaApi("lat_xxx...");
 *
 * // Get latest Euromillones result
 * Map<String, Object> result = api.results.getLatest("euromillones");
 * System.out.println(result.get("data"));
 *
 * // Check your numbers
 * Map<String, Object> check = api.results.checkNumbers("euromillones",
 *     List.of(4, 15, 23, 38, 42),
 *     List.of(3, 11)
 * );
 * }</pre>
 */
public class LoteriaApi {
    private static final String DEFAULT_BASE_URL = "https://api.loteria-api.com/api/v1";
    private static final int DEFAULT_TIMEOUT = 30;

    /** Results API - Query lottery results */
    public final Results results;

    /** Draws API - Query upcoming draws */
    public final Draws draws;

    /**
     * Create a new Loteria API client with default settings
     *
     * @param apiKey Your API key (get one at https://loteria-api.com)
     * @throws IllegalArgumentException if apiKey is null or empty
     */
    public LoteriaApi(String apiKey) {
        this(apiKey, DEFAULT_BASE_URL, DEFAULT_TIMEOUT);
    }

    /**
     * Create a new Loteria API client with custom base URL
     *
     * @param apiKey Your API key
     * @param baseUrl Custom base URL for the API
     */
    public LoteriaApi(String apiKey, String baseUrl) {
        this(apiKey, baseUrl, DEFAULT_TIMEOUT);
    }

    /**
     * Create a new Loteria API client with full configuration
     *
     * @param apiKey Your API key
     * @param baseUrl Base URL for the API
     * @param timeout Request timeout in seconds
     * @throws IllegalArgumentException if apiKey is null or empty
     */
    public LoteriaApi(String apiKey, String baseUrl, int timeout) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalArgumentException("apiKey is required");
        }

        HttpClient client = new HttpClient(apiKey, baseUrl, timeout);
        this.results = new Results(client);
        this.draws = new Draws(client);
    }
}
