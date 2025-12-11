package com.allendowney.thinkdast;

import java.util.HashMap;
import java.util.Map;

/**
 * A class that counts the occurrences of terms in a page.
 */
public class TermCounter {

    private String label;
    private Map<String, Integer> map;

    public TermCounter(String label) {
        this.label = label;
        this.map = new HashMap<>();
    }

    public String getLabel() {
        return label;
    }

    public int size() {
        int total = 0;
        for (Integer count : map.values()) {
            total += count;
        }
        return total;
    }

    public void processTerm(String term) {
        map.put(term, get(term) + 1);
    }

    public int get(String term) {
        return map.getOrDefault(term, 0);
    }

    public Map<String, Integer> getMap() {
        return map;
    }

    public void put(String term, int count) {
        map.put(term, count);
    }

    public String toString() {
        return label + ": " + map.toString();
    }
}
