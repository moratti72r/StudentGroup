package org.studentgroup.service;

import org.studentgroup.model.Student;
import org.studentgroup.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getStudentsByGroupId(Long groupId) {
        return studentRepository.findByGroupIdOrderByFullNameAsc(groupId);
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}
