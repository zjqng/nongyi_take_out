package com.nongyi.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.nongyi.entity.Employee;
import com.nongyi.mapper.EmployeeMapper;
import com.nongyi.service.EmployeeService;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService {
}
