package com.loteriaapi.sdk.resources;

import com.loteriaapi.sdk.HttpClient;
import com.loteriaapi.sdk.LoteriaApiException;

import java.util.Map;

/**
 * Draws API - Query upcoming draws
 */
public class Draws {
    private final HttpClient client;

    public Draws(HttpClient client) {
        this.client = client;
    }

    /**
     * Get all upcoming draws
     */
    public Map<String, Object> listUpcoming(Map<String, Object> params) throws LoteriaApiException {
        return client.get("/draws/upcoming", params);
    }

    public Map<String, Object> listUpcoming() throws LoteriaApiException {
        return listUpcoming(null);
    }

    /**
     * Get the next draw for each game type
     */
    public Map<String, Object> getNextAll() throws LoteriaApiException {
        return client.get("/draws/upcoming/next");
    }

    /**
     * Get upcoming draws for a specific game type
     */
    public Map<String, Object> listUpcomingByGame(String gameType, Map<String, Object> params) throws LoteriaApiException {
        return client.get("/draws/upcoming/" + gameType, params);
    }

    public Map<String, Object> listUpcomingByGame(String gameType) throws LoteriaApiException {
        return listUpcomingByGame(gameType, null);
    }

    /**
     * Get a specific draw by ID
     */
    public Map<String, Object> getById(String drawId) throws LoteriaApiException {
        return client.get("/draws/" + drawId);
    }
}
