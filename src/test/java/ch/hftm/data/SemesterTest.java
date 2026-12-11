package ch.hftm.data;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SemesterTest {

    private static Course createCourse(double... marks) {
        Course course = new Course();
        for (double mark : marks)
            course.getMarks().add(CourseTest.createMark(mark, 1));
        return course;
    }

    @Test
    void averageIsDashWithoutCourses() {
        assertEquals("-", new Semester().getAverageString());
    }

    @Test
    void averageIsDashWithoutMarks() {
        Semester semester = new Semester();
        semester.getCourses().add(createCourse());

        assertEquals("-", semester.getAverageString());
    }

    @Test
    void averageWithOnlyOneCourse() {
        Semester semester = new Semester();
        semester.getCourses().add(createCourse(5, 6));

        assertEquals("5.50", semester.getAverageString());
    }

    @Test
    void averageOfCourseAverages() {
        Semester semester = new Semester();
        semester.getCourses().add(createCourse(4));
        semester.getCourses().add(createCourse(5, 6));

        assertEquals("4.75", semester.getAverageString());
    }

    @Test
    void coursesWithoutMarksAreIgnored() {
        Semester semester = new Semester();
        semester.getCourses().add(createCourse());
        semester.getCourses().add(createCourse(5));

        assertEquals("5.00", semester.getAverageString());
    }
}
