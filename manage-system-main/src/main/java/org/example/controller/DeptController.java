package org.example.controller;

import com.example.pojo.Dept;
import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    // 添加部门
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info("新增部门: {}", dept);
        deptService.addDept(dept);
        return Result.success();
    }

    // 查询部门列表
    @GetMapping
    public Result list() {
        log.info("查询列表");
        List<Dept> deptList = deptService.getTable();
        return Result.success(deptList);
    }

    // 删除部门
    @DeleteMapping
    public Result deleteById(Integer id) {
        log.info("删除部门, id: {}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    // 根据id获取部门信息
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
       log.info("查询部门, id: {}", id);
       Dept dept = deptService.getById(id);
       return Result.success(dept);
    }

    // 更新部门
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info("更新部门, dept: {}", dept);
        deptService.updateById(dept);
        return Result.success();
    }
}
