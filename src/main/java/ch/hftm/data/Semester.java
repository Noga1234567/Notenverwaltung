package ch.hftm.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Semester extends TreeEntry implements Serializable {
    private int id;
    private String name;

    private List<Course> courses = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    @Override
    public String getDetails() {
        return name;
    }

}
