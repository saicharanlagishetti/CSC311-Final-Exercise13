/** 
 * CSC311 Final Project - Search operations (AND, OR, MINUS)
 * Added Javadoc header for documentation requirement.
 */




package com.allendowney.thinkdast;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a simple search result mapping URLs to relevance scores.
 */
public class WikiSearch {

    private Map<String, Integer> counts;

    public WikiSearch(Map<String, Integer> map) {
        this.counts = map;
    }

    public Integer getRelevance(String url) {
        return counts.getOrDefault(url, 0);
    }

    /** AND operation: intersection of results */
    public WikiSearch and(WikiSearch other) {
        Map<String, Integer> result = new HashMap<>();

        for (String url : counts.keySet()) {
            if (other.counts.containsKey(url)) {
                int relevance = this.getRelevance(url) + other.getRelevance(url);
                result.put(url, relevance);
            }
        }
        return new WikiSearch(result);
    }

    /** OR operation: union of results */
    public WikiSearch or(WikiSearch other) {
        Map<String, Integer> result = new HashMap<>(counts);

        for (String url : other.counts.keySet()) {
            int relevance = this.getRelevance(url) + other.getRelevance(url);
            result.put(url, relevance);
        }
        return new WikiSearch(result);
    }

    /** MINUS operation: remove URLs present in the other result */
    public WikiSearch minus(WikiSearch other) {
        Map<String, Integer> result = new HashMap<>();

        for (String url : counts.keySet()) {
            if (!other.counts.containsKey(url)) {
                result.put(url, this.getRelevance(url));
            }
        }
        return new WikiSearch(result);
    }

    public Map<String, Integer> getMap() {
        return counts;
    }
}
