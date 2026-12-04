package at.fh.technikum.paperless_common.business.integration.search;

import lombok.Getter;

/**
 * Enum for Properties used for Searching.
 */
@Getter
public enum SearchProperty {
    NAME("name"),
    LABELS("labels"),
    CONTENT("content"),
    SUMMARY("summary");

    private final String elasticProp;

    SearchProperty(String elasticProp) {
        this.elasticProp = elasticProp;
    }

    public static SearchProperty fromElasticProp(String elasticProp) {
        for (SearchProperty searchProperty : SearchProperty.values()) {
            if (searchProperty.elasticProp.equals(elasticProp)) {
                return searchProperty;
            }
        }
        return null;
    }

}
