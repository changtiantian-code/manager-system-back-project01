package org.example.service;

import com.example.pojo.Dept;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface DeptService {
    void addDept(Dept dept);

    List<Dept> getTable();

    void deleteById(Integer id);

    Dept getById(Integer id);

    void updateById(Dept dept);
}
