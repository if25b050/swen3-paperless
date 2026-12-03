package at.fh.technikum.paperless_rest.search.business.model;

import at.fh.technikum.paperless_rest.document.business.model.DocumentModel;

public record DocumentSearchResultModel(DocumentModel document, SearchType type)  {
}
