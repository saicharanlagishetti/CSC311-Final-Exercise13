/**
 * CSC311 Final Project - WikiIndex
 * Added documentation for indexing system.
 */



package com.allendowney.thinkdast;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A simple inverted index mapping terms to (URL → count).
 */
public class WikiIndex {

    private Map<String, Map<String, Integer>> index;

    public WikiIndex() {
        index = new HashMap<>();
    }

    /**
     * Add all terms from a page into the index.
     */
    public void indexPage(String url, List<String> words) {
        TermCounter counter = new TermCounter(url);

        for (String word : words) {
            counter.processTerm(word);
        }

        // add each term count into the inverted index
        for (String term : counter.getMap().keySet()) {
            int count = counter.get(term);

            if (!index.containsKey(term)) {
                index.put(term, new HashMap<>());
            }

            index.get(term).put(url, count);
        }
    }

    /**
     * Search the index for a term and return a WikiSearch object.
     */
    public WikiSearch search(String term) {
        Map<String, Integer> map = index.getOrDefault(term, new HashMap<>());
        return new WikiSearch(map);
    }

    public Map<String, Map<String, Integer>> getIndex() {
        return index;
    }
}
