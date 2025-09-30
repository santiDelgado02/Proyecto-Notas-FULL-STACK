import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CategoryService } from '../../../services/category.service';
import { RouterModule, Router } from '@angular/router';

@Component({
  selector: 'app-create-category',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './create-category.component.html',
  styleUrls: ['./create-category.component.css'],
})
export class CreateCategoryComponent {
  name = '';
  errorMessage = '';
  loading = false;

  constructor(private categoryService: CategoryService, private router: Router) {}

  createCategory() {
    if (!this.name.trim()) {
      this.errorMessage = 'Category name is required';
      return;
    }

    this.loading = true;
    this.categoryService.createCategory({ name: this.name }).subscribe({
      next: () => {
        this.loading = false;
        this.router.navigate(['/categories']); // vuelve al listado
      },
      error: (err) => {
        console.error(err);
        this.errorMessage = 'Error creating category';
        this.loading = false;
      },
    });
  }

  cancel() {
    this.router.navigate(['/categories']);
  }
}
