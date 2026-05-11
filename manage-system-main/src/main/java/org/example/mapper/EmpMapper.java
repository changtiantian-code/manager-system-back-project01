package org.example.mapper;

import com.example.pojo.Emp;
import com.example.pojo.EmpParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper  {

    public List<Emp> getTable(EmpParam empParam);

    @Delete("delete from emp where id =#{id}")
    void deleteById(Integer id);

    void deleteByIds(List<Integer> ids);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into " +
            "emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            " values (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void addEmp(Emp emp);

    Emp getEmpById(Integer id);


    void updateEmp(Emp emp);

    @Select("select e.* from emp e where e.job = 1")
    List<Emp> getMaster();

}
