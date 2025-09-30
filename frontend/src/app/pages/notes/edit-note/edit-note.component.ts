import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NoteService } from '../../../services/note.service';
import { Note } from '../../../models/note.model';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-edit-note',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './edit-note.component.html',
  styleUrls: ['./edit-note.component.css'],
})
export class EditNoteComponent implements OnInit {
  note!: Note;
  loading = true;

  constructor(
    private route: ActivatedRoute,
    private noteService: NoteService,
    private router: Router
  ) {}

  ngOnInit(): void {
    const noteId = this.route.snapshot.paramMap.get('id');
    if (noteId) {
      this.noteService.getNoteById(noteId).subscribe({
        next: (note) => {
          this.note = note;
          this.loading = false;
        },
        error: () => {
          this.loading = false;
        },
      });
    }
  }

  updateNote() {
    if (!this.note) return;
    this.noteService.updateNote(this.note.id!, this.note).subscribe({
      next: () => this.router.navigate(['/notes']),
      error: (err) => console.error(err),
    });
  }

  cancel() {
    this.router.navigate(['/notes']);
  }
}
