package com.kamusgimmick.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Hasil pencarian: entri utama, alternatif, dan saran kata. */
public final class SearchResult {
    private final boolean found;
    private final KamusEntry primary;
    private final List<KamusEntry> alternatives;
    private final List<String> suggestions;
    private final String direction;

    public SearchResult(boolean found, KamusEntry primary,
                        List<KamusEntry> alternatives, List<String> suggestions,
                        String direction) {
        this.found = found;
        this.primary = primary;
        this.alternatives = alternatives == null ? new ArrayList<>() : alternatives;
        this.suggestions = suggestions == null ? new ArrayList<>() : suggestions;
        this.direction = direction == null ? "" : direction;
    }

    public static SearchResult notFound(List<String> suggestions) {
        return new SearchResult(false, null, Collections.emptyList(), suggestions, "");
    }

    public boolean found() { return found; }
    public KamusEntry primary() { return primary; }
    public List<KamusEntry> alternatives() { return Collections.unmodifiableList(alternatives); }
    public List<String> suggestions() { return Collections.unmodifiableList(suggestions); }
    public String direction() { return direction; }
}
