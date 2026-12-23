/*
 * Copyright (c) 2026. XzeelArcadia & Lumistra Labs. All Rights Reserved.
 * Copyright (c) 2026. Liminalia. GPL 3.0 Licensed.
 * Inspired by Traveler's Titles by YUNG-GANG.
 */

package id.xzeelarcadia.liminalia.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ResourceSuggestionsTest {
    @Test
    void matchesFullIdentifierPrefix() {
        assertTrue(ResourceSuggestions.matches("minecraft:plains", "mine"));
        assertTrue(ResourceSuggestions.matches("minecraft:plains", ""));
    }

    @Test
    void matchesPathPrefixWithoutNamespace() {
        assertTrue(ResourceSuggestions.matches("minecraft:plains", "pla"));
        assertFalse(ResourceSuggestions.matches("minecraft:plains", "ains"));
    }

    @Test
    void ignoresCase() {
        assertTrue(ResourceSuggestions.matches("minecraft:Plains", "PLA"));
    }

    @Test
    void rejectsOtherNamespaces() {
        assertFalse(ResourceSuggestions.matches("minecraft:plains", "terralith"));
        assertFalse(ResourceSuggestions.matches("terralith:plains_hills", "minecraft"));
    }
}
