package org.example.mapper;

import com.example.pojo.Emp;
import com.example.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    void addEmpExpr(List<EmpExpr> exprList);

    void deleteEmpExpr(List<Integer> empIds);
}
