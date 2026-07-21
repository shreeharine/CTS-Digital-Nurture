import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { map, catchError, tap, retry } from 'rxjs/operators';
import { Course } from '../models/course';

@Injectable({
  providedIn: 'root'
})
export class CourseService {

  private apiUrl = 'http://localhost:3000/courses';

  // Fallback data when API is not available
  private courses: Course[] = [
    { id: 1, name: 'Data Structures', code: 'CS101', credits: 4, gradeStatus: 'passed', enrolled: true },
    { id: 2, name: 'Algorithms', code: 'CS102', credits: 3, gradeStatus: 'pending', enrolled: false },
    { id: 3, name: 'Database Systems', code: 'CS103', credits: 4, gradeStatus: 'failed', enrolled: false },
    { id: 4, name: 'Operating Systems', code: 'CS104', credits: 3, gradeStatus: 'passed', enrolled: true },
    { id: 5, name: 'Computer Networks', code: 'CS105', credits: 4, gradeStatus: 'pending', enrolled: false }
  ];

  constructor(private http: HttpClient) {}

  // GET all courses from API
  // tap - side effect for logging (does not modify stream)
  // map - filters out courses with 0 credits
  // retry - retries 2 times on failure
  // catchError - handles errors gracefully
  getCourses(): Observable<Course[]> {
    return this.http.get<Course[]>(this.apiUrl).pipe(
      tap(courses => console.log('Courses loaded:', courses.length)),
      map(courses => courses.filter(c => c.credits > 0)),
      retry(2),
      catchError(err => {
        console.error('Failed to load courses:', err);
        return throwError(() => new Error('Failed to load courses. Please try again.'));
      })
    );
  }

  // GET course by ID
  getCourseById(id: number): Observable<Course> {
    return this.http.get<Course>(`${this.apiUrl}/${id}`).pipe(
      catchError(err => throwError(() => new Error('Course not found.')))
    );
  }

  // POST - create new course
  createCourse(course: Omit<Course, 'id'>): Observable<Course> {
    return this.http.post<Course>(this.apiUrl, course);
  }

  // PUT - update course
  updateCourse(course: Course): Observable<Course> {
    return this.http.put<Course>(`${this.apiUrl}/${course.id}`, course);
  }

  // DELETE - delete course
  deleteCourse(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  // Fallback method for local data
  getLocalCourses(): Course[] {
    return this.courses;
  }

  getLocalCourseById(id: number): Course | undefined {
    return this.courses.find(c => c.id === id);
  }

  addCourse(course: Course): void {
    this.courses.push(course);
  }
}