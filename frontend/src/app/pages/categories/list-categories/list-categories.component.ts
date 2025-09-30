import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CategoryService } from '../../../services/category.service';
import { Category } from '../../../models/category.model';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-list-categories',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './list-categories.component.html',
  styleUrls: ['./list-categories.component.css'],
})
export class ListCategoriesComponent implements OnInit {
  // Store all categories locally
  categories: Category[] = [];

  // Track which categories are in edit mode
  editMode: { [key: string]: boolean } = {};

  constructor(
    private categoryService: CategoryService,
    private router: Router
  ) {}

  ngOnInit() {
    // Load categories when component initializes
    this.loadCategories();
  }

  // Fetch all categories from the backend
  loadCategories() {
    this.categoryService.getAllCategories().subscribe({
      next: (cats) => (this.categories = cats),
      error: (err) => console.error(err),
    });
  }

  // Toggle edit mode for a specific category
  toggleEdit(id: string) {
    this.editMode[id] = !this.editMode[id];
  }

  // Update the category name in the backend
  updateCategory(category: Category) {
    // Only the 'name' field is updated
    this.categoryService.updateCategoryName(category.id!, category.name ).subscribe({
      next: () => {
        this.editMode[category.id!] = false; // exit edit mode after saving
        // No need to reload all categories from backend
      },
      error: (err) => console.error(err),
    });
  }

  // Delete a category
  deleteCategory(id: string) {
    this.categoryService.deleteCategory(id).subscribe({
      next: () => {
        // Remove the category from the local array instead of reloading all
        this.categories = this.categories.filter((c) => c.id !== id);
      },
      error: (err) => console.error(err),
    });
  }

  cancel(id: string) {
  this.editMode[id] = false;
  }
}
