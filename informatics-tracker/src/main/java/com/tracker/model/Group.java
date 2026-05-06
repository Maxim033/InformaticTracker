package com.tracker.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Group {

    private final int id;
    private String name;
    private final List<Student> students;

    public Group(int id, String name) {
        this.id = id;
        this.name = name;
        this.students = new ArrayList<>();
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    public List<Student> getStudentsMutable() {
        return students;
    }

    @Override
    public String toString() {
        return String.format("Group{id=%d, name='%s', students=%d}", id, name, students.size());
    }
}
