package at.fh.technikum.paperless_rest.search.api.dto.response;

import java.util.Set;

public record SearchedDocumentWrapperResponse(SearchedDocumentResponse document, Set<String> types) {

}
