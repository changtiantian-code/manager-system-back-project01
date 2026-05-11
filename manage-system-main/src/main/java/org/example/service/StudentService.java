package org.example.service;

import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentParam studentParam);

    void deleteStudentById(Integer id);

    void deleteStudentByIds(List<Integer> ids);

    void violationStudentById(Integer id);

    void addStudent(Student student);

    Student getStudentById(Integer id);

    void editStudent(Student student);
}
