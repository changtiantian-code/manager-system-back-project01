package org.example.controller;

import com.example.pojo.Emp;
import com.example.pojo.EmpParam;
import com.example.pojo.PageResult;
import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpParam empParam) {
        log.info("分页查询, 参数: {}", empParam);
        PageResult<Emp> empPagerResult = empService.page(empParam);
        return Result.success(empPagerResult);
    }

    @DeleteMapping
    public Result deleteById(Integer id) {
        log.info("删除员工, 参数: {}", id);
        empService.deleteById(id);
        return Result.success();
    }

    // 批量删除
    @DeleteMapping("/batch")
    public Result deleteByIds(@RequestParam List<Integer> ids) {
        log.info("批量删除员工, ids: {}", ids);
        empService.deleteByIds(ids);
        return Result.success();
    }

    // 新增员工
    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("新增员工, 参数: {}", emp);
        empService.addEmp(emp);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getEmpById(@PathVariable Integer id) {
        log.info("查询员工, id: {}", id);
        Emp emp = empService.getEmpById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result updateEmp(@RequestBody Emp emp){
        log.info("更新员工, 参数: {}", emp);
        empService.updateEmp(emp);
        return Result.success();
    }

    @GetMapping("/master")
    public Result getMaster() {
        log.info("查询列表");
        List<Emp> empList = empService.getMaster();
        return Result.success(empList);
    }



}
