import { ComponentFixture, TestBed } from '@angular/core/testing';
import { vi } from 'vitest';
import { CourseCard } from './course-card';
import { By } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { provideStore } from '@ngrx/store';
import { courseReducer } from '../../store/course/course.reducer';

describe('CourseCard', () => {
  let component: CourseCard;
  let fixture: ComponentFixture<CourseCard>;

  const mockCourse = {
    id: 1,
    name: 'Data Structures',
    code: 'CS101',
    credits: 4,
    gradeStatus: 'passed' as const,
    enrolled: true
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CourseCard],
      providers: [
        provideHttpClient(),
        provideRouter([]),
        provideStore({ course: courseReducer })
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(CourseCard);
    component = fixture.componentInstance;
  });

  it('should create', () => {
    component.course = mockCourse;
    fixture.detectChanges();
    expect(component).toBeTruthy();
  });

  it('should display course name from @Input', () => {
    component.course = mockCourse;
    fixture.detectChanges();
    const h3 = fixture.debugElement.query(By.css('h3'));
    expect(h3.nativeElement.textContent).toContain('Data Structures');
  });

  it('should emit enrollRequested with course id on enroll click', () => {
    component.course = mockCourse;
    fixture.detectChanges();
    vi.spyOn(component.enrollRequested, 'emit');
    const buttons = fixture.debugElement.queryAll(By.css('button'));
    buttons[0].nativeElement.click();
    fixture.detectChanges();
    expect(component.enrollRequested.emit).toHaveBeenCalledWith(1);
  });

  it('should toggle isExpanded when Show Details clicked', () => {
    component.course = mockCourse;
    fixture.detectChanges();
    expect(component.isExpanded).toBe(false);
    const buttons = fixture.debugElement.queryAll(By.css('button'));
    buttons[1].nativeElement.click();
    fixture.detectChanges();
    expect(component.isExpanded).toBe(true);
  });

  it('should log course changes in ngOnChanges', () => {
    vi.spyOn(console, 'log');
    fixture.componentRef.setInput('course', mockCourse);
    fixture.detectChanges();
    expect(console.log).toHaveBeenCalled();
  });
});