import {DocumentResponse} from './document-response';

export interface DocumentResponseWrapper {
  document: DocumentResponse,
  types: "NAME" | "CONTENT" | "SUMMARY" | "LABELS",
}
