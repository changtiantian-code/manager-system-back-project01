package org.example.service.impl;


import com.example.pojo.ClassParam;
import com.example.pojo.Clazz;
import com.example.pojo.PageResult;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.ClassMapper;
import org.example.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Slf4j
@Service
public class ClassServiceImpl implements ClassService {
    @Autowired
    private ClassMapper classMapper;

    @Override
    public PageResult<Clazz> page(ClassParam classParam) {
        log.info("分页查询: {}", classParam);
        PageHelper.startPage(classParam.getPage(), classParam.getPageSize());
        List<Clazz> clazzList = classMapper.list(classParam);
        PageInfo<Clazz> pageInfo = new PageInfo<>(clazzList);
        PageResult<Clazz> result = new PageResult<>();
        result.setRows(pageInfo.getList());
        result.setTotal(pageInfo.getTotal());
        return result;
    }

    @Override
    public void deleteClass(Integer id) {
        log.info("删除: {}", id);
        classMapper.deleteClass(id);
    }

    @Override
    public void addClass(Clazz clazz) {
        clazz.setLastOperateTime(LocalDateTime.now());
        log.info("添加: {}", clazz);
        classMapper.addClass(clazz);
    }

    @Override
    public Clazz getClassById(Integer id) {
        return classMapper.getClassById(id);
    }

    @Override
    public void editClass(Clazz clazz) {
        log.info("编辑: {}", clazz);
        clazz.setLastOperateTime(LocalDateTime.now());
        classMapper.editClass(clazz);
    }

    @Override
    public List<Clazz> getClazz(String name) {
        return classMapper.getClazz(name);
    }


}
