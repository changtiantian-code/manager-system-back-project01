package org.example.controller;

import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentParam;
import lombok.extern.slf4j.Slf4j;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@Slf4j
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result getStudentTable (StudentParam studentParam) {
        log.info("分页查询: {}", studentParam);
        PageResult<Student> result = studentService.page(studentParam);
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result deleteStudentById (@PathVariable Integer id) {
        log.info("id: {}", id);
        studentService.deleteStudentById(id);
        return Result.success();
    }
    
    @DeleteMapping("/batch/{ids}")
    public Result deleteStudentByIds (@PathVariable List<Integer> ids) {
        log.info("ids:{}", ids);
        studentService.deleteStudentByIds(ids);
        return Result.success();
    }

    @PutMapping("/violation/{id}")
    public Result violationStudentById (@PathVariable Integer id) {
        log.info("id: {}", id);
        studentService.violationStudentById(id);
        return Result.success();
    }

    @PostMapping
    public Result addStudent (@RequestBody Student student) {
        if (student == null) {
            return Result.error("请求数据不能为空");
        }
        log.info("student: {}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getStudentById (@PathVariable Integer id) {
        log.info("id: {}", id);
        Student student = studentService.getStudentById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result editStudent(@RequestBody Student student) {
        log.info("student: {}", student);
        studentService.editStudent(student);
        return Result.success();
    }
}
