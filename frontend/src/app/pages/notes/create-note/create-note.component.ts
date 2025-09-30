import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { NoteService } from '../../../services/note.service';

@Component({
  selector: 'app-create-note',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-note.component.html',
  styleUrls: ['./create-note.component.css'],
})
export class CreateNoteComponent {
  title = '';
  content = '';

  constructor(private noteService: NoteService, private router: Router) {}

  // -------------------- CREATE NOTE --------------------
  createNote() {
    if (!this.title || !this.content) return;
    this.noteService.createNote({ title: this.title, content: this.content })
      .subscribe({
        next: () => this.router.navigate(['/notes']),
        error: (err) => console.error(err)
      });
  }

  cancel() {
    this.router.navigate(['/notes']);
  }
}
