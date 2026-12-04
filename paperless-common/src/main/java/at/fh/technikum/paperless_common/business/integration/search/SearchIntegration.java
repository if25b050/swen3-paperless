package at.fh.technikum.paperless_common.business.integration.search;

import java.util.List;
import java.util.UUID;

/**
 * Service which is used to integrate with Free-Text-Search.
 */
public interface SearchIntegration {

    /**
     * Function which searches the content of the documents
     * and returns a list of matching {@link SearchResult SearchResults}.
     */
    List<SearchResult> search(String searchTerm);

    /**
     * Function which searches the content of the documents
     * and returns a list of matching {@link SearchResult SearchResults}.
     * <p>
     * The limit-parameter can be used to limit the maximum amount of results.
     */
    List<SearchResult> search(String searchTerm, int limit);

    /**
     * Function which retrieves the content of a given Document-UUID.
     */
    String getContent(UUID uuid);

    /**
     * Function which indexes a new Document-Entry.
     */
    void indexDocument(UUID uuid, String filename, List<String> labels);

    /**
     * Function which updates an indexed Document-Entry with the specified name and labels.
     */
    void updateDocumentName(UUID uuid, String name, List<String> labels);


    /**
     * Function which updates an indexed Document-Entry with the specified content.
     */
    void updateDocumentContent(UUID uuid, String content);

    /**
     * Function which updates an indexed Document-Entry with the specified summary.
     */
    void updateDocumentSummary(UUID uuid, String summary);


    /**
     * Function which deletes the entry of a given Document-UUID.
     */
    void deleteDocument(UUID uuid);
}
