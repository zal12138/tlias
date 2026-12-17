package com.monica.service;

import com.monica.pojo.Emp;
import com.monica.pojo.EmpQueryParam;
import com.monica.pojo.PageResult;

import java.util.List;

public interface EmpService {

    //分页查询
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    //批量删除员工
    void delete(List<Integer> ids);

    //添加员工
    void add(Emp emp);
}
