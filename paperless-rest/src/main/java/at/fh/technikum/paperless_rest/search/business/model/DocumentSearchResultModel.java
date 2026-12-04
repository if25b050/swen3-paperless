package at.fh.technikum.paperless_rest.search.business.model;

import at.fh.technikum.paperless_common.business.integration.search.SearchProperty;
import at.fh.technikum.paperless_rest.document.business.model.DocumentModel;

import java.util.Set;

public record DocumentSearchResultModel(DocumentModel document, Set<SearchProperty> types) {
}
