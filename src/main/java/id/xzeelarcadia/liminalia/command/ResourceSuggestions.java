/*
 * Copyright (c) 2026. XzeelArcadia & Lumistra Labs. All Rights Reserved.
 * Copyright (c) 2026. Liminalia. GPL 3.0 Licensed.
 * Inspired by Traveler's Titles by YUNG-GANG.
 */

package id.xzeelarcadia.liminalia.command;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.resources.Identifier;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

final class ResourceSuggestions {
    private ResourceSuggestions() {
    }

    static boolean matches(String candidate, String typed) {
        String value = candidate.toLowerCase(Locale.ROOT);
        String prefix = typed.toLowerCase(Locale.ROOT);
        if (value.startsWith(prefix)) {
            return true;
        }
        int separator = value.indexOf(':');
        return separator >= 0 && value.startsWith(prefix, separator + 1);
    }

    static CompletableFuture<Suggestions> suggest(Stream<Identifier> identifiers, SuggestionsBuilder builder) {
        String typed = builder.getRemaining();
        identifiers.map(Identifier::toString)
                .filter(value -> matches(value, typed))
                .sorted()
                .forEach(builder::suggest);
        return builder.buildFuture();
    }
}
