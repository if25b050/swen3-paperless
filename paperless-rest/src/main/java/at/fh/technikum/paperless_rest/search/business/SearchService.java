package at.fh.technikum.paperless_rest.search.business;

import at.fh.technikum.paperless_common.business.integration.search.SearchIntegration;
import at.fh.technikum.paperless_rest.common.model.ValidationModel;
import at.fh.technikum.paperless_rest.document.dal.DocumentRepoService;
import at.fh.technikum.paperless_rest.search.business.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static at.fh.technikum.paperless_common.business.BusinessUtil.kv;

@Service
@Slf4j
public class SearchService {
    private final DocumentRepoService documentRepoService;
    private final SearchIntegration searchIntegration;

    public SearchService(DocumentRepoService documentRepoService, SearchIntegration searchIntegration) {
        this.documentRepoService = documentRepoService;
        this.searchIntegration = searchIntegration;
    }

    public DocumentSearchResultsModel searchDocuments(DocumentSearchModel searchModel) {
        log.debug("Try to search document-metadata with {}, {} and {}",
                kv("search", searchModel.search()), kv("page", searchModel.page()),
                kv("pageSize", searchModel.pageSize()));
        ValidationModel.validate(searchModel);
        // TODO Implement real stuff

        List<DocumentSearchResultModel> foundDocuments = searchIntegration.search(searchModel.search())
                .stream().map(documentRepoService::getDocumentById)
                .map(documentModel -> new DocumentSearchResultModel(documentModel, SearchType.CONTENT))
                .toList();

        return new DocumentSearchResultsModel(foundDocuments, new SearchPagingModel(foundDocuments.size(), foundDocuments.size()));
    }
}
