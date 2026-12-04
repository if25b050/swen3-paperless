package at.fh.technikum.paperless_common.business.integration.search;

import jakarta.validation.constraints.NotBlank;

/**
 * Model which represents an update to the content of an {@link ElasticsearchDocument}.
 */
public record ElasticsearchUpdateContentModel(@NotBlank String content) {
}
