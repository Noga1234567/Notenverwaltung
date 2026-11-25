package ch.hftm.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course extends TreeEntry implements Serializable {

    private int id;
    private String number;
    private String name;

    private List<Mark> marks = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Mark> getMarks() {
        return marks;
    }

    public void setMarks(List<Mark> marks) {
        this.marks = marks;
    }

    @Override
    public String getDetails() {
        return (number != null ? number + " - " : "") + name;
    }

}
