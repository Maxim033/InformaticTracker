package com.tracker.ui;

import com.tracker.model.Group;
import com.tracker.model.Student;
import com.tracker.service.GroupService;
import com.tracker.service.StudentService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleUI {

    private final GroupService groupService;
    private final StudentService studentService;
    private final Scanner scanner;

    public ConsoleUI(GroupService groupService, StudentService studentService) {
        this.groupService = groupService;
        this.studentService = studentService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Учёт сданных задач по Информатике ===");
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = readLine();
            switch (choice) {
                case "1" -> handleGroups();
                case "2" -> handleStudents();
                case "3" -> handleTasks();
                case "0" -> {
                    System.out.println("До свидания!");
                    running = false;
                }
                default -> System.out.println("Неизвестная команда. Попробуйте ещё раз.");
            }
        }
    }

    // ─── Главное меню ────────────────────────────────────────────────────────

    private void printMainMenu() {
        System.out.println();
        System.out.println("──────────────────────────────");
        System.out.println("  ГЛАВНОЕ МЕНЮ");
        System.out.println("  1. Управление группами");
        System.out.println("  2. Управление студентами");
        System.out.println("  3. Отметить задачу");
        System.out.println("  0. Выход");
        System.out.print("Выберите: ");
    }

    // ─── Группы ──────────────────────────────────────────────────────────────

    private void handleGroups() {
        System.out.println();
        System.out.println("  ГРУППЫ:");
        System.out.println("  1. Показать все группы");
        System.out.println("  2. Создать группу");
        System.out.println("  3. Удалить группу");
        System.out.print("Выберите: ");
        String choice = readLine();
        switch (choice) {
            case "1" -> listGroups();
            case "2" -> createGroup();
            case "3" -> deleteGroup();
            default -> System.out.println("Неизвестная команда.");
        }
    }

    private void listGroups() {
        List<Group> groups = groupService.getAllGroups();
        if (groups.isEmpty()) {
            System.out.println("Групп пока нет.");
            return;
        }
        System.out.println();
        System.out.printf("%-5s %-20s %-10s%n", "ID", "Название", "Студентов");
        System.out.println("-".repeat(38));
        for (Group g : groups) {
            int count = studentService.getStudentsByGroup(g.getId()).size();
            System.out.printf("%-5d %-20s %-10d%n", g.getId(), g.getName(), count);
        }
    }

    private void createGroup() {
        System.out.print("Введите название группы: ");
        String name = readLine();
        try {
            Group group = groupService.createGroup(name);
            System.out.println("Группа создана: " + group);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void deleteGroup() {
        listGroups();
        System.out.print("Введите ID группы для удаления: ");
        int id = readInt();
        if (id < 0) return;
        try {
            groupService.deleteGroup(id);
            System.out.println("Группа удалена (вместе со всеми студентами).");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ─── Студенты ─────────────────────────────────────────────────────────────

    private void handleStudents() {
        System.out.println();
        System.out.println("  СТУДЕНТЫ:");
        System.out.println("  1. Показать студентов группы");
        System.out.println("  2. Добавить студента");
        System.out.println("  3. Удалить студента");
        System.out.print("Выберите: ");
        String choice = readLine();
        switch (choice) {
            case "1" -> listStudents();
            case "2" -> addStudent();
            case "3" -> removeStudent();
            default -> System.out.println("Неизвестная команда.");
        }
    }

    private void listStudents() {
        listGroups();
        System.out.print("Введите ID группы: ");
        int groupId = readInt();
        if (groupId < 0) return;
        try {
            List<Student> students = studentService.getStudentsByGroup(groupId);
            if (students.isEmpty()) {
                System.out.println("В группе нет студентов.");
                return;
            }
            printStudentTable(students);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void printStudentTable(List<Student> students) {
        System.out.println();
        System.out.printf("%-5s %-25s %-6s %-6s %-6s%n", "ID", "Имя", "Зад.1", "Зад.2", "Зад.3");
        System.out.println("-".repeat(52));
        for (Student s : students) {
            boolean[] t = s.getTasks();
            System.out.printf("%-5d %-25s %-6s %-6s %-6s%n",
                    s.getId(), s.getName(),
                    t[0] ? "✓" : "✗",
                    t[1] ? "✓" : "✗",
                    t[2] ? "✓" : "✗");
        }
    }

    private void addStudent() {
        listGroups();
        System.out.print("Введите ID группы: ");
        int groupId = readInt();
        if (groupId < 0) return;
        System.out.print("Введите имя студента: ");
        String name = readLine();
        try {
            Student student = studentService.addStudent(groupId, name);
            System.out.println("Студент добавлен: " + student);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void removeStudent() {
        listGroups();
        System.out.print("Введите ID группы для просмотра студентов: ");
        int groupId = readInt();
        if (groupId < 0) return;
        try {
            List<Student> students = studentService.getStudentsByGroup(groupId);
            if (students.isEmpty()) {
                System.out.println("В группе нет студентов.");
                return;
            }
            printStudentTable(students);
            System.out.print("Введите ID студента для удаления: ");
            int studentId = readInt();
            if (studentId < 0) return;
            studentService.removeStudent(studentId);
            System.out.println("Студент удалён.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ─── Задачи ──────────────────────────────────────────────────────────────

    private void handleTasks() {
        listGroups();
        System.out.print("Введите ID группы: ");
        int groupId = readInt();
        if (groupId < 0) return;
        try {
            List<Student> students = studentService.getStudentsByGroup(groupId);
            if (students.isEmpty()) {
                System.out.println("В группе нет студентов.");
                return;
            }
            printStudentTable(students);
            System.out.print("Введите ID студента: ");
            int studentId = readInt();
            if (studentId < 0) return;
            System.out.print("Введите номер задачи (1-3): ");
            int taskNum = readInt();
            if (taskNum < 1 || taskNum > 3) {
                System.out.println("Номер задачи должен быть от 1 до 3.");
                return;
            }
            System.out.print("Статус (1 - сдал, 0 - не сдал): ");
            int status = readInt();
            studentService.setTaskStatus(studentId, taskNum, status == 1);
            System.out.println("Статус задачи обновлён.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ─── Утилиты ─────────────────────────────────────────────────────────────

    private String readLine() {
        return scanner.nextLine().trim();
    }

    private int readInt() {
        String line = readLine();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Ожидается число.");
            return -1;
        }
    }
}
