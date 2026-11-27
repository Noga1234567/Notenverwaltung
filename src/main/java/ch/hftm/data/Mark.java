package ch.hftm.data;

import java.io.Serializable;

public class Mark extends TreeEntry implements Serializable {

    private int id;
    private String exam;
    private double mark;
    private double weight;

    public int getId() {
        return id;
    }

    public void setId(int id) {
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
}
