package at.fh.technikum.paperless_common.business.integration.search;

import java.util.Set;
import java.util.UUID;

/**
 * Object which corresponds to one found document, with the properties which were found.
 *
 * @param uuid
 * @param hitProperties
 */
public record SearchResult(UUID uuid, Set<SearchProperty> hitProperties) {
}
