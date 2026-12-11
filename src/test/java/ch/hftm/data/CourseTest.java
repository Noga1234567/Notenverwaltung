package ch.hftm.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class CourseTest {

    static Mark createMark(double value, double weight) {
        Mark mark = new Mark();
        mark.setMark(value);
        mark.setWeight(weight);
        return mark;
    }

    @Test
    void averageIsNullWithoutMarks() {
        assertNull(new Course().getAverage());
    }

    @Test
    void averageOfEquallyWeightedMarks() {
        Course course = new Course();
        course.getMarks().add(createMark(4, 1));
        course.getMarks().add(createMark(5, 1));

        assertEquals(4.5, course.getAverage(), 0.0001);
    }

    @Test
    void averageRespectsWeight() {
        Course course = new Course();
        course.getMarks().add(createMark(4, 1));
        course.getMarks().add(createMark(6, 2));

        assertEquals(16.0 / 3, course.getAverage(), 0.0001);
    }
}
