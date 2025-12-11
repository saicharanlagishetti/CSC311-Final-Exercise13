package com.allendowney.thinkdast;

import java.util.List;
import java.util.Map;

/**
 * Simple runner to test the search functionality manually.
 */
public class Main {
    public static void main(String[] args) {

        WikiFetcher fetcher = new WikiFetcher();
        WikiIndex index = new WikiIndex();

        // Fake URLs for your local tests
        String url1 = "page1";
        String url2 = "page2";

        // Fetch "page" contents (our WikiFetcher returns sample text)
        List<String> words1 = fetcher.fetchWikipedia(url1);
        List<String> words2 = fetcher.fetchWikipedia(url2);

        // Index the pages
        index.indexPage(url1, words1);
        index.indexPage(url2, words2);

        // Example search terms
        String term1 = "sample";
        String term2 = "testing";

        // Do some searches
        WikiSearch result1 = index.search(term1);
        WikiSearch result2 = index.search(term2);

        // AND, OR, MINUS demo
        WikiSearch andResult = result1.and(result2);
        WikiSearch orResult = result1.or(result2);
        WikiSearch minusResult = result1.minus(result2);

        System.out.println("Search for '" + term1 + "': " + result1.getMap());
        System.out.println("Search for '" + term2 + "': " + result2.getMap());
        System.out.println("AND result: " + andResult.getMap());
        System.out.println("OR result: " + orResult.getMap());
        System.out.println("MINUS result: " + minusResult.getMap());
    }
}
