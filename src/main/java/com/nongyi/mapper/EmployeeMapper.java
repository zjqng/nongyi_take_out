package com.nongyi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.nongyi.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EmployeeMapper extends BaseMapper<Employee> {
}
