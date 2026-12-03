import {DocumentResponse} from './response/document-response';

export interface DocumentSearchResult {
  document: DocumentResponse;
  type: 'filename' | 'content';
  snippet?: string;
}
