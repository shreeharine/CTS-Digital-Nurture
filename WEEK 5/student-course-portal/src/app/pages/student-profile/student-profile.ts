import { Component, OnInit } from '@angular/core';
import { Course } from '../../models/course';
import { Enrollment } from '../../services/enrollment';

@Component({
  selector: 'app-student-profile',
  imports: [],
  templateUrl: './student-profile.html',
  styleUrl: './student-profile.css'
})
export class StudentProfile implements OnInit {
  enrolledCourses: Course[] = [];

  constructor(private enrollmentService: Enrollment) {}

  ngOnInit() {
    this.enrolledCourses = this.enrollmentService.getEnrolledCourses();
  }
}