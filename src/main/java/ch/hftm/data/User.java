package ch.hftm.data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class User implements Serializable { 

    private int id;
    private String username;

    private List<Semester> semester = new LinkedList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Semester> getSemester() {
        return semester;
    }

    public void setSemester(List<Semester> semester) {
        this.semester = semester;
    }

}
