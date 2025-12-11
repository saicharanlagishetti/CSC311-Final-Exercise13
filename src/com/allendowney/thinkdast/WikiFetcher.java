package com.allendowney.thinkdast;

import java.util.Arrays;
import java.util.List;

/**
 * A simplified WikiFetcher used for testing.
 * Instead of fetching real pages, it returns sample text.
 */
public class WikiFetcher {

    public List<String> fetchWikipedia(String url) {
        // Fake content for testing the TermCounter and WikiSearch
        String text = "this is a sample wikipedia page with sample text for testing search functionality";
        return Arrays.asList(text.split(" "));
    }
}
