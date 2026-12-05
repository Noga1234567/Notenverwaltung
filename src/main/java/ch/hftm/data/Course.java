package ch.hftm.data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class Course extends TreeEntry implements Serializable {

    private Integer id;
    private String number;
    private String name;

    private List<Mark> marks = new LinkedList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public Double getAverage() {
        double totalWeightedMarks = marks.stream().mapToDouble(m -> m.getMark() * m.getWeight()).sum();
        double totalWeight  = marks.stream().mapToDouble(m -> m.getWeight()).sum();
        if (totalWeight > 0)
            return totalWeightedMarks / totalWeight;
        return null;
    }

    public String getAverageString() {
        Double average = getAverage();
        if (average != null)
            return String.format("%.2f", average);
        return null;
    }

    @Override
    public String getDetails() {
        String average = getAverageString();
        return (number != null ? number + " - " : "") + name + (average != null ? " (" + average + ")" : "");
    }

    @Override
    public String getType() {
        return "Course";
    }

    @Override
    public String getTypeAndTitle() {
        return "Course " + number + " - " + name;
    }

}
