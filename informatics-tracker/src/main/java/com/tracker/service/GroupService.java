package com.tracker.service;

import com.tracker.model.Group;
import com.tracker.repository.GroupRepository;
import com.tracker.repository.inmemory.InMemoryGroupRepository;
import com.tracker.repository.inmemory.InMemoryStudentRepository;

import java.util.List;
import java.util.Optional;


public class GroupService {

    private final InMemoryGroupRepository groupRepository;
    private final InMemoryStudentRepository studentRepository;

    public GroupService(InMemoryGroupRepository groupRepository,
                        InMemoryStudentRepository studentRepository) {
        this.groupRepository = groupRepository;
        this.studentRepository = studentRepository;
    }

    public Group createGroup(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название группы не может быть пустым");
        }
        int id = groupRepository.nextId();
        Group group = new Group(id, name.trim());
        return groupRepository.save(group);
    }

    public void deleteGroup(int groupId) {
        if (!groupRepository.existsById(groupId)) {
            throw new IllegalArgumentException("Группа с id=" + groupId + " не найдена");
        }
        // Каскадное удаление студентов
        studentRepository.deleteByGroupId(groupId);
        groupRepository.deleteById(groupId);
    }

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Optional<Group> getGroupById(int id) {
        return groupRepository.findById(id);
    }
}
