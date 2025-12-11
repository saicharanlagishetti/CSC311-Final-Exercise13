package com.allendowney.thinkdast;

/**
 * A simple class representing (URL, relevance) pairs.
 * Used for sorting search results.
 */
public class Card implements Comparable<Card> {

    public String url;
    public int relevance;

    public Card(String url, int relevance) {
        this.url = url;
        this.relevance = relevance;
    }

    @Override
    public int compareTo(Card other) {
        // Higher relevance should come first
        return other.relevance - this.relevance;
    }

    @Override
    public String toString() {
        return String.format("(%s, %d)", url, relevance);
    }
}
