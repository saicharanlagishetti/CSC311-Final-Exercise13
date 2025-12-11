/**
 * CSC311 Final Project - JUnit tests for WikiSearch.
 * Added documentation for testing functionality.
 */
package com.allendowney.thinkdast;

import static org.junit.Assert.*;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;

public class WikiSearchTest {

    @Test
    public void testAnd() {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 1);
        map1.put("b", 2);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("b", 2);
        map2.put("c", 3);

        WikiSearch search1 = new WikiSearch(map1);
        WikiSearch search2 = new WikiSearch(map2);

        WikiSearch result = search1.and(search2);

        assertEquals(1, result.getMap().size());
        assertEquals(4, (int) result.getRelevance("b"));
    }

    @Test
    public void testOr() {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 1);
        map1.put("b", 2);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("b", 2);
        map2.put("c", 3);

        WikiSearch search1 = new WikiSearch(map1);
        WikiSearch search2 = new WikiSearch(map2);

        WikiSearch result = search1.or(search2);

        assertEquals(3, result.getMap().size());
        assertEquals(1, (int) result.getRelevance("a"));
        assertEquals(4, (int) result.getRelevance("b"));
        assertEquals(3, (int) result.getRelevance("c"));
    }

    @Test
    public void testMinus() {
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 1);
        map1.put("b", 2);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("b", 2);
        map2.put("c", 3);

        WikiSearch search1 = new WikiSearch(map1);
        WikiSearch search2 = new WikiSearch(map2);

        WikiSearch result = search1.minus(search2);

        assertEquals(1, result.getMap().size());
        assertEquals(1, (int) result.getRelevance("a"));
    }
}
