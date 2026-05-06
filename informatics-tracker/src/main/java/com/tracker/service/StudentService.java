package com.tracker.service;

import com.tracker.model.Student;
import com.tracker.repository.GroupRepository;
import com.tracker.repository.inmemory.InMemoryGroupRepository;
import com.tracker.repository.inmemory.InMemoryStudentRepository;

import java.util.List;
import java.util.Optional;


public class StudentService {

    private final InMemoryGroupRepository groupRepository;
    private final InMemoryStudentRepository studentRepository;

    public StudentService(InMemoryGroupRepository groupRepository,
                          InMemoryStudentRepository studentRepository) {
        this.groupRepository = groupRepository;
        this.studentRepository = studentRepository;
    }

    public Student addStudent(int groupId, String name) {
        if (!groupRepository.existsById(groupId)) {
            throw new IllegalArgumentException("Группа с id=" + groupId + " не найдена");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не может быть пустым");
        }
        int id = studentRepository.nextId();
        Student student = new Student(id, name.trim());
        return studentRepository.save(student, groupId);
    }

    public void removeStudent(int studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Студент с id=" + studentId + " не найден");
        }
        studentRepository.deleteById(studentId);
    }

    public List<Student> getStudentsByGroup(int groupId) {
        if (!groupRepository.existsById(groupId)) {
            throw new IllegalArgumentException("Группа с id=" + groupId + " не найдена");
        }
        return studentRepository.findByGroupId(groupId);
    }

    public Optional<Student> getStudentById(int id) {
        return studentRepository.findById(id);
    }

    /**
     * Отмечает задачу студента как сданную или нет.
     * @param taskNumber номер задачи от 1 до 3
     */
    public void setTaskStatus(int studentId, int taskNumber, boolean done) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Студент с id=" + studentId + " не найден"));
        student.setTaskDone(taskNumber - 1, done);
    }
}
