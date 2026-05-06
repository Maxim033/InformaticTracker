package com.tracker.repository.inmemory;

import com.tracker.model.Group;
import com.tracker.model.Student;
import com.tracker.repository.GroupRepository;
import com.tracker.repository.StudentRepository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Integer, Student> store = new LinkedHashMap<>();
    // groupId -> список studentId, чтобы быстро находить студентов группы
    private final Map<Integer, List<Integer>> groupIndex = new HashMap<>();
    private final AtomicInteger idSequence = new AtomicInteger(1);

    @Override
    public Student save(Student student, int groupId) {
        store.put(student.getId(), student);
        groupIndex.computeIfAbsent(groupId, k -> new ArrayList<>()).add(student.getId());
        return student;
    }

    @Override
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Student> findByGroupId(int groupId) {
        List<Integer> ids = groupIndex.getOrDefault(groupId, Collections.emptyList());
        List<Student> result = new ArrayList<>();
        for (int id : ids) {
            Student s = store.get(id);
            if (s != null) result.add(s);
        }
        return result;
    }

    @Override
    public void deleteById(int id) {
        store.remove(id);
        // Чистим индекс
        for (List<Integer> ids : groupIndex.values()) {
            ids.remove(Integer.valueOf(id));
        }
    }

    /** Удаляет всех студентов группы (при удалении группы) */
    public void deleteByGroupId(int groupId) {
        List<Integer> ids = groupIndex.remove(groupId);
        if (ids != null) {
            for (int id : ids) {
                store.remove(id);
            }
        }
    }

    @Override
    public boolean existsById(int id) {
        return store.containsKey(id);
    }

    public int nextId() {
        return idSequence.getAndIncrement();
    }
}
