package org.example.service.impl;

import com.example.pojo.Emp;
import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.StudentMapper;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Student> page(StudentParam studentParam) {
        log.info("分页查询: {}", studentParam);
        PageHelper.startPage(studentParam.getPage(), studentParam.getPageSize());
        List<Student> studentList = studentMapper.getTable(studentParam);
        PageInfo<Student> pageInfo = new PageInfo<>(studentList);
        PageResult<Student> result = new PageResult<>();
        result.setRows(pageInfo.getList());
        result.setTotal(pageInfo.getTotal());
        return result;
    }

    @Override
    public void deleteStudentById(Integer id) {
        log.info("id: {}", id);
        studentMapper.deleteStudentById(id);
    }

    @Override
    public void deleteStudentByIds(List<Integer> ids) {
        studentMapper.deleteStudentByIds(ids);
    }

    @Override
    public void violationStudentById(Integer id) {
        log.info("id: {}", id);
        studentMapper.violationStudentById(id);
    }

    @Override
    public void addStudent(Student student) {
        log.info("添加学生: {}", student);
        student.setUpdateTime(LocalDateTime.now());
        student.setCreateTime(LocalDateTime.now());
        studentMapper.addStudent(student);
    }

    @Override
    public Student getStudentById(Integer id) {
        log.info("id: {}", id);
        return studentMapper.getStudentById(id);
    }

    @Override
    public void editStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.editStudent(student);
    }

}
