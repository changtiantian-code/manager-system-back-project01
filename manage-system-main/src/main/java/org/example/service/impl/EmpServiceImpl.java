package org.example.service.impl;

import com.example.pojo.Emp;
import com.example.pojo.EmpExpr;
import com.example.pojo.EmpParam;
import com.example.pojo.PageResult;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.EmpExprMapper;
import org.example.mapper.EmpMapper;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;

    @Override
    public PageResult<Emp> page(EmpParam empParam) {
        log.info("分页查询: {}", empParam);
        PageHelper.startPage(empParam.getPage(), empParam.getPageSize());
        List<Emp> empList = empMapper.getTable(empParam);
        PageInfo<Emp> pageInfo = new PageInfo<>(empList);
        PageResult<Emp> result = new PageResult<>();
        result.setRows(pageInfo.getList());
        result.setTotal(pageInfo.getTotal());

        return result;
    }

    @Override
    public void deleteById(Integer id) {
        log.info("id: {}", id);
        empMapper.deleteById(id);
        empExprMapper.deleteEmpExpr((Arrays.asList(id)));
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        log.info("ids:{}", ids);
        empMapper.deleteByIds(ids);
        empExprMapper.deleteEmpExpr(ids);
    }

    @Override
    public void addEmp(Emp emp) {
        if (emp.getJob() != null && emp.getJob().isEmpty()) {
            emp.setJob(null);
        }
        if (emp.getSalary() != null && emp.getSalary() == 0) {
            emp.setSalary(null);
        }
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.addEmp(emp);
        log.info("emp: {}", emp);
        // 工作经验
        List<EmpExpr> exprList = emp.getEmpExprList();
        if (!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(expr -> {
                expr.setEmpId(emp.getId());
            });
            empExprMapper.addEmpExpr(exprList);
        }
    }

    @Override
    public Emp getEmpById(Integer id) {
        log.info("id: {}", id);
        return empMapper.getEmpById(id);
    }

    @Override
    public void updateEmp(Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateEmp(emp);

        empExprMapper.deleteEmpExpr(Arrays.asList(emp.getId()));
        List<EmpExpr> empExprList = emp.getEmpExprList();
        if(!CollectionUtils.isEmpty(empExprList)) {
            empExprList.forEach(expr -> {
                expr.setEmpId(emp.getId());
            });
            empExprMapper.addEmpExpr(empExprList);
        }
    }

    @Override
    public List<Emp> getMaster() {
        return empMapper.getMaster();
    }


}
