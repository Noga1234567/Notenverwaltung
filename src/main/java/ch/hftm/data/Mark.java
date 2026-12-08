package ch.hftm.data;

import java.io.Serializable;

public class Mark extends TreeEntry implements Serializable {

    private Integer id;
    private String exam;
    private double mark;
    private double weight;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getExam() {
        return exam;
    }

    public void setExam(String exam) {
        this.exam = exam;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }


    @Override
    public String getDetails() {
        return exam + ": " + mark;
    }

    @Override
    public String getType() {
        return "Mark";
    }

    @Override
    public String getTypeAndTitle() {
        return "Mark for Exam " + exam + " (" + mark + ")";
    }
}
