package com.tracker.repository.inmemory;

import com.tracker.model.Group;
import com.tracker.repository.GroupRepository;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryGroupRepository implements GroupRepository {

    private final Map<Integer, Group> store = new LinkedHashMap<>();
    private final AtomicInteger idSequence = new AtomicInteger(1);

    @Override
    public Group save(Group group) {
        store.put(group.getId(), group);
        return group;
    }

    @Override
    public Optional<Group> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Group> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(int id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(int id) {
        return store.containsKey(id);
    }

    /** Генерирует следующий уникальный ID */
    public int nextId() {
        return idSequence.getAndIncrement();
    }
}
