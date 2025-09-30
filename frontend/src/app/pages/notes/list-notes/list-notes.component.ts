import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { NoteService } from '../../../services/note.service';
import { CategoryService } from '../../../services/category.service';
import { Observable } from 'rxjs';
import { Note } from '../../../models/note.model';
import { Category } from '../../../models/category.model';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-list-notes',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './list-notes.component.html',
  styleUrls: ['./list-notes.component.css'],
})
export class ListNotesComponent implements OnInit {
  notes$!: Observable<Note[]>;
  categories$!: Observable<Category[]>;
  currentFilter: 'all' | 'active' | 'archived' = 'all' ;
  selectedCategory: string = '';

  constructor(
    private noteService: NoteService,
    private categoryService: CategoryService
  ) {}

  ngOnInit(): void {
    this.loadNotes();
    this.categories$ = this.categoryService.getAllCategories();
  }

  loadNotes(): void {
    switch (this.currentFilter) {
      case 'active':
        this.notes$ = this.noteService.getActiveNotes();
        break;
      case 'archived':
        this.notes$ = this.noteService.getArchivedNotes();
        break;
      case 'all':
        this.notes$ = this.noteService.getAllNotes();
        break;
      default:
        this.notes$ = this.noteService.getActiveNotes();
    }

    // Apply category filter if selected
    if (this.selectedCategory) {
      this.notes$ = this.noteService.getNotesByCategory(this.selectedCategory);
    }
  }

  setFilter(filter: | 'active' | 'archived' | 'all'): void {
    this.currentFilter = filter;
    this.selectedCategory = ''; // reset category filter when changing main filter
    this.loadNotes();
  }

  filterByCategory(categoryId: string) {
    this.selectedCategory = categoryId;
    this.loadNotes();
  }

  getCategoryNames(note: Note): string {
  return note.categories?.map(c => c.name).join(', ') || '';
}

  deleteNote(id: string): void {
    if (!confirm('Are you sure you want to delete this note?')) return;

    this.noteService.deleteNote(id).subscribe({
      next: () => this.loadNotes(),
      error: (err) => console.error('Error deleting note:', err),
    });
  }

  toggleArchive(note: Note): void {
    this.noteService.archiveNote(note.id!, !note.archived).subscribe({
      next: () => this.loadNotes(),
      error: (err) => console.error('Error archiving note:', err),
    });
  }
}
