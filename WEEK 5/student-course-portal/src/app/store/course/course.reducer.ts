import { createReducer, on } from '@ngrx/store';
import { Course } from '../../models/course';
import { loadCourses, loadCoursesSuccess, loadCoursesFailure, enrollInCourse, unenrollFromCourse } from './course.actions';

export interface CourseState {
  courses: Course[];
  loading: boolean;
  error: string | null;
  enrolledCourseIds: number[];
}

export const initialState: CourseState = {
  courses: [],
  loading: false,
  error: null,
  enrolledCourseIds: []
};

export const courseReducer = createReducer(
  initialState,
  on(loadCourses, state => ({ ...state, loading: true, error: null })),
  on(loadCoursesSuccess, (state, { courses }) => ({ ...state, courses, loading: false })),
  on(loadCoursesFailure, (state, { error }) => ({ ...state, error, loading: false })),
  on(enrollInCourse, (state, { courseId }) => ({
    ...state,
    enrolledCourseIds: [...state.enrolledCourseIds, courseId]
  })),
  on(unenrollFromCourse, (state, { courseId }) => ({
    ...state,
    enrolledCourseIds: state.enrolledCourseIds.filter(id => id !== courseId)
  }))
);
