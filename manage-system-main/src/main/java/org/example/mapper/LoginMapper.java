package org.example.mapper;

import com.example.pojo.Emp;
import com.example.pojo.Login;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface LoginMapper {
    @Select("select password from emp where id=#{id}")
    String getPasswordById(Integer id);

    @Update("update emp set password=#{newPassword} where id=#{id}")
    public void editPassword(Login login);

    @Select("select id, username from emp where username=#{username} and password=#{password}")
    public Emp login(Login login);
}
