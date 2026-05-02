import { Component, OnInit, inject } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { UserService } from '../services/user.service';
import { User } from '../models/user.model';

@Component({
  selector: 'app-user-form',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './user-form.component.html',
  styleUrl: './user-form.component.css',
})
export class UserFormComponent implements OnInit {
  private userService = inject(UserService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  user: User = { name: '', address: '', email: '' };
  isEditMode = false;
  currentUserId: number | null = null;
  isLoading = false;
  message = '';
  isError = false;

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];
    this.currentUserId = id ? +id : null;

    if (this.currentUserId) {
      this.isEditMode = true;
      this.isLoading = true;

      this.userService.getUserById(this.currentUserId).subscribe({
        next: (data) => {
          this.user = data;
          this.isLoading = false;
        },
        error: (e) => {
          this.message = 'Failed to load user.';
          this.isError = true;
          this.isLoading = false;
          console.error(e);
        }
      });
    }
  }

  saveUser(): void {
    this.isLoading = true;
    this.message = '';

    if (this.isEditMode && this.currentUserId) {
      this.userService.updateUser(this.currentUserId, this.user).subscribe({
        next: () => {
          this.isLoading = false;
          this.router.navigate(['/users']); // list auto-refreshes via BehaviorSubject
        },
        error: (e) => {
          this.message = 'Failed to update user.';
          this.isError = true;
          this.isLoading = false;
          console.error(e);
        }
      });
    } else {
      this.userService.createUser(this.user).subscribe({
      next: () => {
  console.log('=== Save success ===');
  this.userService.loadUsers();
  this.isLoading = false;
  this.router.navigate(['/users']).then(result => {
    console.log('=== Navigation result:', result, '===');
  }); // list auto-refreshes via BehaviorSubject
        },
        error: (e) => {
          this.message = 'Failed to create user.';
          this.isError = true;
          this.isLoading = false;
          console.error(e);
        }
      });
    }
  }

  cancel(): void {
    this.router.navigate(['/users']);
  }
}