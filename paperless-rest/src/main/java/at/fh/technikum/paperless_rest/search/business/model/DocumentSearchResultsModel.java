package at.fh.technikum.paperless_rest.search.business.model;

import java.util.List;

public record DocumentSearchResultsModel(List<DocumentSearchResultModel> list, SearchPagingModel paging) {
}
