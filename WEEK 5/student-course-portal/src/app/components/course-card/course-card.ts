import { Component, Input, Output, EventEmitter, OnChanges, SimpleChanges } from '@angular/core';
import { NgSwitch, NgSwitchCase, NgSwitchDefault, NgClass, NgStyle } from '@angular/common';
import { Router } from '@angular/router';
import { Highlight } from '../../directives/highlight';
import { CreditLabelPipe } from '../../pipes/credit-label-pipe';
import { Enrollment } from '../../services/enrollment';

@Component({
  selector: 'app-course-card',
  imports: [NgSwitch, NgSwitchCase, NgSwitchDefault, NgClass, NgStyle, Highlight, CreditLabelPipe],
  templateUrl: './course-card.html',
  styleUrl: './course-card.css'
})
export class CourseCard implements OnChanges {
  @Input() course: any;
  @Output() enrollRequested = new EventEmitter<number>();

  isExpanded = false;

  constructor(
    private enrollmentService: Enrollment,
    private router: Router
  ) {}

  get isEnrolled(): boolean {
    return this.enrollmentService.isEnrolled(this.course?.id);
  }

  get cardClasses() {
    return {
      'card--enrolled': this.course?.enrolled,
      'card--full': this.course?.credits >= 4,
      'expanded': this.isExpanded
    };
  }

  get borderColor() {
    switch (this.course?.gradeStatus) {
      case 'passed': return 'green';
      case 'failed': return 'red';
      default: return 'grey';
    }
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes['course']) {
      console.log('course changed:',
        'previous:', changes['course'].previousValue,
        'current:', changes['course'].currentValue
      );
    }
  }

  viewDetail() {
    this.router.navigate(['courses', this.course.id]);
  }

  onEnrollClick() {
    if (this.isEnrolled) {
      this.enrollmentService.unenroll(this.course.id);
    } else {
      this.enrollmentService.enroll(this.course.id);
    }
    this.enrollRequested.emit(this.course.id);
  }

  toggleExpand() {
    this.isExpanded = !this.isExpanded;
  }
}