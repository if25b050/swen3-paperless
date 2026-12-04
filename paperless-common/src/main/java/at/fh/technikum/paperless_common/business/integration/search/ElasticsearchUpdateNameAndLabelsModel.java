package at.fh.technikum.paperless_common.business.integration.search;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * Model which represents an update to the name and labels of an {@link ElasticsearchDocument}.
 */
public record ElasticsearchUpdateNameAndLabelsModel(@NotBlank String name, List<String> labels) {
}
