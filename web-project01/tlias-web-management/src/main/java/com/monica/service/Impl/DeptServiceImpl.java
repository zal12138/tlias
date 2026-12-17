package com.monica.service.Impl;

import com.monica.mapper.DeptMapper;
import com.monica.pojo.Dept;
import com.monica.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;

    //查询所有部门
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    //根据id删除部门
    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);
    }

    //添加部门
    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

    //根据id查询部门
    @Override
    public Dept selectById(Integer id) {
        return deptMapper.selectById(id);
    }

    //修改部门
    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
