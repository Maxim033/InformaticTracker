package com.tracker.repository;

import com.tracker.model.Group;

import java.util.List;
import java.util.Optional;

public interface GroupRepository {

    Group save(Group group);

    Optional<Group> findById(int id);

    List<Group> findAll();

    void deleteById(int id);

    boolean existsById(int id);
}
