package com.university.studentapi.service;

import com.university.studentapi.entity.Student;
import com.university.studentapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // ✅ Correct pagination + sorting + next/prev logic
    @Override
    public Map<String, Object> getAllStudents(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Student> studentPage = studentRepository.findAll(pageable);

        List<Student> students = studentPage.getContent();

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("students", students);
        response.put("currentPage", studentPage.getNumber());
        response.put("pageSize", studentPage.getSize());
        response.put("totalItems", studentPage.getTotalElements());
        response.put("totalPages", studentPage.getTotalPages());
        response.put("sortBy", sortBy);
        response.put("sortDirection", sortDir);
        response.put("isFirst", studentPage.isFirst());
        response.put("isLast", studentPage.isLast());

        // ✅ Build next/prev page URLs dynamically
        String baseUrl = "http://localhost:8080/api/students";
        if (!studentPage.isLast()) {
            response.put("nextPage", baseUrl + "?page=" + (page + 1) + "&size=" + size + "&sortBy=" + sortBy + "&sortDir=" + sortDir);
        } else {
            response.put("nextPage", null);
        }

        if (!studentPage.isFirst()) {
            response.put("prevPage", baseUrl + "?page=" + (page - 1) + "&size=" + size + "&sortBy=" + sortBy + "&sortDir=" + sortDir);
        } else {
            response.put("prevPage", null);
        }

        return response;
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = getStudentById(id);
        if (student == null) return null;

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setCourse(updatedStudent.getCourse());
        student.setAge(updatedStudent.getAge());
        return studentRepository.save(student);
    }

    @Override
    public boolean deleteStudent(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            studentRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public List<Student> searchByNameOrCourse(String keyword) {
        List<Student> byName = studentRepository.findByNameContainingIgnoreCase(keyword);
        List<Student> byCourse = studentRepository.findByCourseContainingIgnoreCase(keyword);
        byName.addAll(byCourse);
        return byName;
    }
}
