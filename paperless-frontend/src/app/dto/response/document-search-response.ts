import {SearchPagingResponse} from './search-paging-response';
import {DocumentResponseWrapper} from './document-response-wrapper';

export interface DocumentSearchResponse {
  list: DocumentResponseWrapper[];
  paging: SearchPagingResponse;
}
