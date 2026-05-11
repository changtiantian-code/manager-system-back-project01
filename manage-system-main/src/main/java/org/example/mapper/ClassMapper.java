package org.example.mapper;

import com.example.pojo.ClassParam;
import com.example.pojo.Clazz;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClassMapper {

    List<Clazz> list(ClassParam classParam);

    @Delete("delete from class where id=#{id}")
    void deleteClass(Integer id);

    @Insert("insert into class(name, classroom, begin, end, teacher_name, subject, last_operate_time) " +
            "values(#{name}, #{classroom}, #{begin}, #{end}, #{teacherName}, #{subject}, #{lastOperateTime})")
    void addClass(Clazz clazz);

    @Select("select c.* from class c where c.id =#{id}")
    Clazz getClassById(Integer id);

    @Update("update class set " +
            "name=#{name}, " +
            "classroom=#{classroom}, " +
            "begin=#{begin}, " +
            "teacher_name=#{teacherName}, " +
            "subject=#{subject}, " +
            "last_operate_time=#{lastOperateTime} " +
            "where id = #{id}")
    void editClass(Clazz clazz);

    List<Clazz> getClazz(String name);
}
