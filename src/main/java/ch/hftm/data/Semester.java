package ch.hftm.data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class Semester extends TreeEntry implements Serializable {
    private Integer id;
    private String name;

    private List<Course> courses = new LinkedList<>();

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public String getAverageString() {
        if (!courses.isEmpty()) {
            Double totalAverage = 0d;
            int count = 0;
            for (Course c : courses) {
                Double courseAverage = c.getAverage();
                if (courseAverage != null) {
                    totalAverage += courseAverage;
                    count++;
                }
            }
            if (count > 1)
                return String.format("%.2f", totalAverage / count);
        }
        return "-";
    }

    @Override
    public String getDetails() {
        return name;
    }

    @Override
    public String getType() {
        return "Semester";
    }

    @Override
    public String getTypeAndTitle() {
        return "Semester " + name;
    }

}
