package com.tracker.repository;

import com.tracker.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student, int groupId);

    Optional<Student> findById(int id);

    List<Student> findByGroupId(int groupId);

    void deleteById(int id);

    boolean existsById(int id);
}
