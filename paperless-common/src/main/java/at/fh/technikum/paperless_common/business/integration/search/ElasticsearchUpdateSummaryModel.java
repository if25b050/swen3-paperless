package at.fh.technikum.paperless_common.business.integration.search;

import jakarta.validation.constraints.NotBlank;

/**
 * Model which represents an update to the summary of an {@link ElasticsearchDocument}.
 */
public record ElasticsearchUpdateSummaryModel(@NotBlank String summary) {
}
