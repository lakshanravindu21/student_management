package com.university.studentapi.service;

import com.university.studentapi.entity.Student;
import java.util.List;
import java.util.Map;

public interface StudentService {
    Student addStudent(Student student);
    Map<String, Object> getAllStudents(int page, int size, String sortBy, String sortDir);
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    boolean deleteStudent(Long id);
    List<Student> searchByNameOrCourse(String keyword);
}
