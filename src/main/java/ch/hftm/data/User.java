package ch.hftm.data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class User implements Serializable { 

    private int id;
    private String username;
    private Integer currentSemesterId;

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

    public Integer getCurrentSemesterId() {
        return currentSemesterId;
    }

    public void setCurrentSemesterId(Integer currentSemesterId) {
        this.currentSemesterId = currentSemesterId;
    }

    public Semester getCurrentSemester() {
        if (currentSemesterId == null) {
            return null;
        }

        for (Semester current : semester) {
            if (current.getId() == currentSemesterId) {
                return current;
            }
        }
        return null;
    }

    public List<Semester> getSemester() {
        return semester;
    }

    public void setSemester(List<Semester> semester) {
        this.semester = semester;
    }

}
