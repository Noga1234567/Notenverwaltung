package ch.hftm.data;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class UserTest {

    private static User createUserWithSemesters(int... semesterIds) {
        User user = new User();
        for (int id : semesterIds) {
            Semester semester = new Semester();
            semester.setId(id);
            user.getSemester().add(semester);
        }
        return user;
    }

    @Test
    void noCurrentSemesterSet() {
        User user = createUserWithSemesters(1, 2);

        assertNull(user.getCurrentSemester());
    }

    @Test
    void findsCurrentSemester() {
        User user = createUserWithSemesters(1, 2);
        user.setCurrentSemesterId(2);

        assertSame(user.getSemester().get(1), user.getCurrentSemester());
    }

    @Test
    void findsCurrentSemesterWithLargeId() {
        User user = createUserWithSemesters(500, 1000);
        user.setCurrentSemesterId(1000);

        assertSame(user.getSemester().get(1), user.getCurrentSemester());
    }

    @Test
    void unknownCurrentSemesterIdReturnsNull() {
        User user = createUserWithSemesters(1);
        user.setCurrentSemesterId(99);

        assertNull(user.getCurrentSemester());
    }
}
