import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NoteService } from '../../../services/note.service';
import { CategoryService } from '../../../services/category.service';
import { Note } from '../../../models/note.model';
import { Category } from '../../../models/category.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-manage-categories',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manage-categories.component.html',
  styleUrls: ['./manage-categories.component.css'],
})
export class ManageCategoriesComponent implements OnInit {
  note!: Note;
  assignedCategories: Category[] = [];
  availableCategories: Category[] = [];
  loading = false;
  errorMessage = '';

  constructor(
    private noteService: NoteService,
    private categoryService: CategoryService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const noteId = this.route.snapshot.paramMap.get('id');
    if (noteId) this.loadNoteAndCategories(noteId);
  }

  private loadNoteAndCategories(noteId: string): void {
    this.loading = true;
    this.noteService.getNoteById(noteId).subscribe({
      next: (note) => {
        this.note = note;
        this.assignedCategories = note.categories || [];
        this.loadAllCategories();
      },
      error: (err) => {
        console.error(err);
        this.errorMessage = 'Error loading note';
        this.loading = false;
      },
    });
  }

  private loadAllCategories(): void {
    this.categoryService.getAllCategories().subscribe({
      next: (allCategories) => {
        this.availableCategories = allCategories.filter(
          (cat) => !this.assignedCategories.find((ac) => ac.id === cat.id)
        );
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.errorMessage = 'Error loading categories';
        this.loading = false;
      },
    });
  }

  addCategory(categoryId: string): void {
    this.noteService.addCategoryToNote(this.note.id!, categoryId).subscribe({
      next: (updatedNote) => {
        this.note = updatedNote;
        this.assignedCategories = updatedNote.categories || [];
        this.loadAllCategories();
      },
      error: (err) => console.error(err),
    });
  }

  removeCategory(categoryId: string): void {
    this.noteService.removeCategoryFromNote(this.note.id!, categoryId).subscribe({
      next: (updatedNote) => {
        this.note = updatedNote;
        this.assignedCategories = updatedNote.categories || [];
        this.loadAllCategories();
      },
      error: (err) => console.error(err),
    });
  }

  backToNotes(): void {
    this.router.navigate(['/notes']);
  }
}
