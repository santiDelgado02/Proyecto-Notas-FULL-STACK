import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Note } from '../models/note.model';
import { Category } from '../models/category.model';
import { environment } from '../environment';

@Injectable({
  providedIn: 'root'
})
export class NoteService {

  private apiUrl = environment.apiUrl+ '/notes';

  constructor(private http: HttpClient) { }

  // -------------------- GET NOTES --------------------
  getAllNotes(): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/all`);
  }

  getNoteById(id: string): Observable<Note> {
    return this.http.get<Note>(`${this.apiUrl}/${id}`);
  }

  getActiveNotes(): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/active`);
  }

  getArchivedNotes(): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/archived`);
  }

  getNotesByCategory(categoryId: string): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/by-category/${categoryId}`);
  }

  // -------------------- CREATE / UPDATE / DELETE --------------------
  createNote(note: Partial<Note>): Observable<Note> {
    return this.http.post<Note>(this.apiUrl, note);
  }

  updateNote(id: string, note: Partial<Note>): Observable<Note> {
    return this.http.patch<Note>(`${this.apiUrl}/${id}`, note);
  }

  deleteNote(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  // -------------------- ARCHIVE / UNARCHIVE --------------------
  archiveNote(id: string, archive: boolean): Observable<Note> {
    return this.http.patch<Note>(`${this.apiUrl}/${id}/archive?archive=${archive}`, {});
  }

  // -------------------- CATEGORY MANAGEMENT --------------------
  addCategoryToNote(noteId: string, categoryId: string): Observable<Note> {
    return this.http.post<Note>(`${this.apiUrl}/${noteId}/categories/${categoryId}`, {});
  }

  removeCategoryFromNote(noteId: string, categoryId: string): Observable<Note> {
    return this.http.delete<Note>(`${this.apiUrl}/${noteId}/categories/${categoryId}`);
  }
}
