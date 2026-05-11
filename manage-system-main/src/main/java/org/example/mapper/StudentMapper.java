package org.example.mapper;

import com.example.pojo.Student;
import com.example.pojo.StudentParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> getTable(StudentParam studentParam);

    @Delete("delete from student where id=#{id}")
    void deleteStudentById(Integer id);

    void deleteStudentByIds(List<Integer> ids);

    @Update("update student set violationCount = violationCount + 1, violationScore = violationScore + 1 where id = #{id}")
    void violationStudentById(Integer id);

    Student getStudentById(Integer id);

    void addStudent(Student student);

    @Update("update student set name = #{name}, degree = #{degree}, clazzId = #{clazzId}, gender = #{gender}, no = #{no}, idCard = #{idCard}, isCollege = #{isCollege}, address = #{address}, phone = #{phone}, gradutionDate = #{gradutionDate}, violationCount = #{violationCount}, violationScore = #{violationScore}, updateTime = #{updateTime} where id = #{id}")
    void editStudent(Student student);
}
