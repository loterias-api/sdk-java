package com.loteriaapi.sdk.resources;

import com.loteriaapi.sdk.HttpClient;
import com.loteriaapi.sdk.LoteriaApiException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Results API - Query lottery results
 */
public class Results {
    private final HttpClient client;

    public Results(HttpClient client) {
        this.client = client;
    }

    /**
     * Get all results with optional filtering and pagination
     */
    public Map<String, Object> list(Map<String, Object> params) throws LoteriaApiException {
        return client.get("/results", params);
    }

    public Map<String, Object> list() throws LoteriaApiException {
        return list(null);
    }

    /**
     * Get the latest result for each game type
     */
    public Map<String, Object> getLatestAll() throws LoteriaApiException {
        return client.get("/results/latest");
    }

    /**
     * Get results for a specific game type
     */
    public Map<String, Object> listByGame(String gameType, Map<String, Object> params) throws LoteriaApiException {
        return client.get("/results/" + gameType, params);
    }

    public Map<String, Object> listByGame(String gameType) throws LoteriaApiException {
        return listByGame(gameType, null);
    }

    /**
     * Get the latest result for a specific game type
     */
    public Map<String, Object> getLatest(String gameType) throws LoteriaApiException {
        return client.get("/results/" + gameType + "/latest");
    }

    /**
     * Get results for a specific date
     */
    public Map<String, Object> getByDate(String gameType, String date) throws LoteriaApiException {
        return client.get("/results/" + gameType + "/date/" + date);
    }

    /**
     * Get results within a date range
     */
    public Map<String, Object> getByDateRange(String gameType, String from, String to, int page, int limit) throws LoteriaApiException {
        Map<String, Object> params = new HashMap<>();
        params.put("from", from);
        params.put("to", to);
        params.put("page", page);
        params.put("limit", limit);
        return client.get("/results/" + gameType + "/range", params);
    }

    public Map<String, Object> getByDateRange(String gameType, String from, String to) throws LoteriaApiException {
        return getByDateRange(gameType, from, to, 1, 10);
    }

    /**
     * Get a specific draw result by ID
     */
    public Map<String, Object> getByDrawId(String gameType, String drawId) throws LoteriaApiException {
        return client.get("/results/" + gameType + "/" + drawId);
    }

    /**
     * Check your numbers against a draw
     */
    public Map<String, Object> checkNumbers(String gameType, List<Integer> numbers, List<Integer> extraNumbers, String drawId) throws LoteriaApiException {
        Map<String, Object> params = new HashMap<>();
        params.put("numbers", numbers);
        if (extraNumbers != null) {
            params.put("extraNumbers", extraNumbers);
        }
        if (drawId != null) {
            params.put("drawId", drawId);
        }
        return client.get("/results/" + gameType + "/check", params);
    }

    public Map<String, Object> checkNumbers(String gameType, List<Integer> numbers, List<Integer> extraNumbers) throws LoteriaApiException {
        return checkNumbers(gameType, numbers, extraNumbers, null);
    }

    public Map<String, Object> checkNumbers(String gameType, List<Integer> numbers) throws LoteriaApiException {
        return checkNumbers(gameType, numbers, null, null);
    }
}
