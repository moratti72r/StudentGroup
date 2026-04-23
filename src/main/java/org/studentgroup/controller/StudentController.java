package org.studentgroup.controller;

import org.springframework.http.HttpStatus;
import org.studentgroup.model.Group;
import org.studentgroup.model.Student;
import org.studentgroup.service.GroupService;
import org.studentgroup.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private GroupService groupService;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @GetMapping("/students")
    public String listStudents(@RequestParam Long groupId, Model model) {
        Group group = groupService.getGroupById(groupId);
        model.addAttribute("group", group);
        model.addAttribute("students", studentService.getStudentsByGroupId(groupId));
        model.addAttribute("newStudent", new Student());
        return "students";
    }

    @PostMapping("/students/add")
    @ResponseBody
    public String addStudent(@RequestParam String fullName, @RequestParam Long groupId) {
        Student student = new Student();
        Group group = new Group();
        group.setId(groupId);
        student.setFullName(fullName);
        student.setGroup(group);
        Student savedStudent = studentService.addStudent(student);
        return renderStudentPartial(savedStudent);
    }

    @PostMapping("/students/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    private String renderStudentPartial(Student student) {
        return "<tr><td>" + student.getCreatedAt().format(formatter) + "</td>" +
                "<td>" + student.getFullName() + "</td>" +
                "<td><button data-id=" + student.getId() + " onclick=\"deleteStudent(this)\">Удалить</button></td></tr>";
    }
}
