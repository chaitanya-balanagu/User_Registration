import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Subject, takeUntil } from 'rxjs';
import { UserService } from '../services/user.service';
import { User } from '../models/user.model';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './user-list.component.html',
  styleUrl: './user-list.component.css',
})
export class UserListComponent implements OnInit, OnDestroy {
  private userService = inject(UserService);

  users: User[] = [];
  isLoading = false;
  errorMessage = '';

  // used to unsubscribe when component is destroyed (memory leak prevention)
  private destroy$ = new Subject<void>();

  ngOnInit(): void {
      console.log('=== UserList ngOnInit fired ===');
    this.isLoading = true;

    // subscribe to the shared users$ observable
    this.userService.users$
      .pipe(takeUntil(this.destroy$)) // auto-unsubscribe on destroy
      .subscribe({
        next: (data) => {
                  console.log('=== users$ emitted:', data.length, 'users ===');

          this.users = data;
          this.isLoading = false;
        },
        error: (e) => {
          this.errorMessage = 'Failed to load users.';
          this.isLoading = false;
          console.error(e);
        }
      });

    // trigger initial load
    this.userService.loadUsers();
  }

  deleteUser(id: number | undefined): void {
    if (!id) return;
    if (!confirm('Are you sure you want to delete this user?')) return;

    this.userService.deleteUser(id).subscribe({
      next: () =>{
        this.userService.loadUsers();
      console.log('User deleted successfully')
      },

      error: (e) => {
        this.errorMessage = 'Failed to delete user.';
        console.error(e);
      }
    });
  }

  // prevent memory leaks
  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
}