package com.tracker;

import com.tracker.repository.inmemory.InMemoryGroupRepository;
import com.tracker.repository.inmemory.InMemoryStudentRepository;
import com.tracker.service.GroupService;
import com.tracker.service.StudentService;
import com.tracker.ui.ConsoleUI;


public class Main {

    public static void main(String[] args) {
        InMemoryGroupRepository groupRepository   = new InMemoryGroupRepository();
        InMemoryStudentRepository studentRepository = new InMemoryStudentRepository();

        GroupService   groupService   = new GroupService(groupRepository, studentRepository);
        StudentService studentService = new StudentService(groupRepository, studentRepository);

        ConsoleUI ui = new ConsoleUI(groupService, studentService);
        ui.start();
    }
}
