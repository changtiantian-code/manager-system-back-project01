package org.example.service;

import com.example.pojo.ClassParam;
import com.example.pojo.Clazz;
import com.example.pojo.PageResult;

import java.util.List;

public interface ClassService {
    PageResult<Clazz> page(ClassParam classParam);

    void deleteClass(Integer id);

    void addClass(Clazz clazz);

    Clazz getClassById(Integer id);

    void editClass(Clazz clazz);

    List<Clazz> getClazz(String name);
}
