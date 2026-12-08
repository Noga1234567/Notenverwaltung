package ch.hftm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import ch.hftm.data.Course;
import ch.hftm.data.Mark;
import ch.hftm.data.Semester;
import ch.hftm.data.User;

public class DBAccess {

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:src/main/resources/DB/marks.db");
    }

    public static int findUserIdByUsername(String username) {
        String sql = "SELECT id FROM user WHERE username = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("Failed to find user by username: " + e.getMessage());
        }

        return insertUser(username); // Insert the user if not found

    }

    private static int insertUser(String username) {
        String sql = "INSERT INTO user(username) VALUES(?) RETURNING id";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                // User inserted successfully
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.out.println("Failed to insert user: " + e.getMessage());
        }
        return -1; // Return -1 if user not found
    }

    public static void setCurrentSemester(int userId, int semesterId) throws SQLException {
        String sql = "UPDATE user SET current_semester_fk = ? WHERE id = ?";
        try (Connection connection = connect();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, semesterId);
            statement.setInt(2, userId);
            statement.executeUpdate();
        }
    }

    public static User saveSemester(Semester semester, int userId) {
        boolean isNewSemester = (semester.getId() == null);
        String sql = isNewSemester ? "INSERT INTO semester(name, user_fk) VALUES(?, ?)"
                : "UPDATE semester SET name = ? WHERE id = ? AND user_fk = ?";

        try (Connection connection = connect();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, semester.getName());
            if (!isNewSemester) {
                statement.setInt(2, semester.getId());
                statement.setInt(3, userId);
            } else {
                statement.setInt(2, userId);
            }
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to save semester: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User deleteSemester(int semesterId, int userId) {
        String sql = "DELETE FROM semester WHERE id = ?";
        try (Connection connection = connect();
                PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.setInt(1, semesterId);
                    statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to delete semester: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User saveCourse(Course course, int semesterId, int userId) {
        boolean isNewCourse = (course.getId() == null);
        String sql = isNewCourse ? "INSERT INTO course(number, name, semester_fk) VALUES(?, ?, ?)"
                : "UPDATE course SET number = ?, name = ?, semester_fk = ? WHERE id = ?";

        try (Connection connection = connect();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, course.getNumber());
            statement.setString(2, course.getName());
            statement.setInt(3, semesterId);
            if (!isNewCourse)
                statement.setInt(4, course.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to save course: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User deleteCourse(int courseId, int userId) {
        String sql = "DELETE FROM course WHERE id = ?";
        try (Connection connection = connect();
                PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.setInt(1, courseId);
                    statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to delete course: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User saveMark(Mark mark, int courseId, int userId) {
        boolean isNewMark = (mark.getId() == null);
        String sql = isNewMark ? "INSERT INTO mark(exam, mark, weight, course_fk) VALUES(?, ?, ?, ?)"
                : "UPDATE mark SET exam = ?, mark = ?, weight = ?, course_fk = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, mark.getExam());
            statement.setDouble(2, mark.getMark());
            statement.setDouble(3, mark.getWeight());
            statement.setInt(4, courseId);
            if (!isNewMark)
                statement.setInt(5, mark.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to save mark: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User deleteMark(int markId, int userId) {
        String sql = "DELETE FROM mark WHERE id = ?";
        try (Connection connection = connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, markId);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Failed to delete mark: " + e.getMessage());
            return null;
        }
        return reload(userId);
    }

    public static User reload(Integer userId) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT u.id AS user_id, u.username, ");
        sb.append("       u.current_semester_fk AS current_semester_id, ");
        sb.append("       s.id AS semester_id, s.name AS semester_name, ");
        sb.append("       c.id AS course_id, c.number AS course_number, c.name AS course_name, ");
        sb.append("       m.id AS mark_id, m.exam, m.mark, m.weight ");
        sb.append("FROM user u ");
        sb.append("LEFT JOIN semester s ON s.user_fk = u.id ");
        sb.append("LEFT JOIN course c ON c.semester_fk = s.id ");
        sb.append("LEFT JOIN mark m ON m.course_fk = c.id ");
        sb.append("WHERE u.id = ? ");
        sb.append("ORDER BY s.id, c.id, m.id");

        try (Connection conn = connect(); PreparedStatement stmt = conn.prepareStatement(sb.toString())) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            User user = null;
            Map<Integer, Semester> semesters = new HashMap<>();
            Map<Integer, Course> courses = new HashMap<>();

            while (rs.next()) {
                if (user == null) {
                    user = new User();
                    user.setId(rs.getInt("user_id"));
                    user.setUsername(rs.getString("username"));
                    user.setCurrentSemesterId(getNullableInt(rs, "current_semester_id"));
                }

                Integer semesterId = getNullableInt(rs, "semester_id");
                if (semesterId != null) {
                    Semester semester = semesters.get(semesterId);
                    if (semester == null) {
                        semester = new Semester();
                        semester.setId(semesterId);
                        semester.setName(rs.getString("semester_name"));
                        semesters.put(semesterId, semester);
                        user.getSemester().add(semester);
                    }

                    Integer courseId = getNullableInt(rs, "course_id");
                    if (courseId != null) {
                        Course course = courses.get(courseId);
                        if (course == null) {
                            course = new Course();
                            course.setId(courseId);
                            course.setNumber(rs.getString("course_number"));
                            course.setName(rs.getString("course_name"));
                            courses.put(courseId, course);
                            semester.getCourses().add(course);
                        }

                        Integer markId = getNullableInt(rs, "mark_id");
                        if (markId != null) {
                            Mark mark = new Mark();
                            mark.setId(markId);
                            mark.setExam(rs.getString("exam"));
                            mark.setMark(rs.getDouble("mark"));
                            mark.setWeight(rs.getDouble("weight"));
                            course.getMarks().add(mark);
                        }
                    }
                }
            }
            return user;
        } catch (SQLException e) {
            System.out.println("Failed to load tasks from the database " + e);
            return null;
        }
    }

    private static Integer getNullableInt(ResultSet rs, String column) throws SQLException {
        int value = rs.getInt(column);
        return rs.wasNull() ? null : value;
    }

}
