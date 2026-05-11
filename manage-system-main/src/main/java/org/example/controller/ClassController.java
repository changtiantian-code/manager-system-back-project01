package org.example.controller;

import com.example.pojo.ClassParam;
import com.example.pojo.Clazz;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.example.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/class")
@RestController
public class ClassController {
    @Autowired
    private ClassService classService;
    @GetMapping
    public Result getTable(
        ClassParam classParam
    ) {
        log.info("查询列表: {}", classParam);
        PageResult<Clazz> pageResult = classService.page(classParam);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除: {}", id);
        classService.deleteClass(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz) {
        log.info("添加: {}", clazz);
        classService.addClass(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getClassById(@PathVariable Integer id) {
        log.info("id: {}", id);
        Clazz clazz = classService.getClassById(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result editClass(@RequestBody Clazz clazz) {
        log.info("修改: {}", clazz);
        classService.editClass(clazz);
        return Result.success();
    }

    @GetMapping("/clazz/{name}")
    public Result getClazz(@PathVariable String name) {
        log.info("获取所有班级");
        List<Clazz> clazzList = classService.getClazz(name);
        return Result.success(clazzList);
    }

}
