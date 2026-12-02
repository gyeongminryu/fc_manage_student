package org.fastcampus.student_management.domain;

import java.util.List;

public class CourseList {

    private final List<Course> courses;

    public CourseList(List<Course> courses) {
        this.courses = courses;
    }


    public void changeAllCoursesFee(int fee) {
        for (Course course : courses) {
            //만약 주말에는 1.5배를 더 받아야한다

            if (course.isSameDay(DayOfWeek.SATURDAY) || course.isSameDay(DayOfWeek.SUNDAY)) {
                course.changeFee((int) (fee * 1.5));
            }
            course.changeFee(fee);
        }
    }
}



