/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

public class SocialNetworkTest {

    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");

    private static final Instant d3 = Instant.parse("2021-02-17T10:00:00Z");
    private static final Instant d4 = Instant.parse("2021-02-17T11:00:00Z");
    private static final Instant d5 = Instant.parse("2021-02-17T12:00:00Z");

    private static final Tweet tweet1 = new Tweet(1, "linhk", "@hungtnit go to usa", d1);
    private static final Tweet tweet2 = new Tweet(2, "linhk", "@vova go to eu #hype", d2);

    private static final Tweet tweet3 = new Tweet(3, "hungtnit", "@linhk go to japan", d3);
    private static final Tweet tweet4 = new Tweet(4, "linhk", "@ttt build a tower", d4);    
    private static final Tweet tweet5 = new Tweet(5, "vova", "@huntnit get money", d5);

    private static final Tweet tweet6 = new Tweet(6, "vova", "@linhk get money", d5);


    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testGuessFollowsGraph() {
        List<Tweet> tweets = List.of(tweet1, tweet2, tweet3, tweet4, tweet5);
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
           

        assertEquals(3, followsGraph.size());
        assertEquals(3, followsGraph.get("linhk").size());
        assertTrue(followsGraph.get("linhk").contains("hungtnit"));
        assertTrue(followsGraph.get("linhk").contains("ttt"));
        assertTrue(followsGraph.get("linhk").contains("vova"));

        assertEquals(1, followsGraph.get("vova").size());
        assertTrue(followsGraph.get("vova").contains("huntnit"));
        assertEquals(1, followsGraph.get("hungtnit").size());
        assertTrue(followsGraph.get("hungtnit").contains("linhk"));
    }

    @Test
    public void testGuessFollowsGraphEmpty() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        
        assertTrue("expected empty list", followsGraph.isEmpty());
    }

    @Test
    public void testInfluencers() {
        List<Tweet> tweets = List.of(tweet1, tweet2, tweet3, tweet4, tweet5, tweet6);
        Map<String, Set<String>> followsGraph = SocialNetwork.guessFollowsGraph(tweets);
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        assertEquals(5, influencers.size());
        assertEquals("linhk", influencers.get(0));
        
    }
    
    @Test
    public void testInfluencersEmpty() {
        Map<String, Set<String>> followsGraph = new HashMap<>();
        List<String> influencers = SocialNetwork.influencers(followsGraph);
        
        assertTrue("expected empty list", influencers.isEmpty());
    }

    /*
     * Warning: all the tests you write here must be runnable against any
     * SocialNetwork class that follows the spec. It will be run against several
     * staff implementations of SocialNetwork, which will be done by overwriting
     * (temporarily) your version of SocialNetwork with the staff's version.
     * DO NOT strengthen the spec of SocialNetwork or its methods.
     * 
     * In particular, your test cases must not call helper methods of your own
     * that you have put in SocialNetwork, because that means you're testing a
     * stronger spec than SocialNetwork says. If you need such helper methods,
     * define them in a different class. If you only need them in this test
     * class, then keep them in this test class.
     */

}
