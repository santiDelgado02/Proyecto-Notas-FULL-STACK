import { Category } from './category.model';

export interface Note {
  id: string;            
  title: string;         
  content: string;       
  archived: boolean;     
  categories: Category[]; 
}