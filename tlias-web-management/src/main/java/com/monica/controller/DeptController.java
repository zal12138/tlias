package com.monica.controller;

import com.monica.pojo.Dept;
import com.monica.pojo.Result;
import com.monica.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {
    @Autowired
    private DeptService deptService;

    //查询所有部门
    @GetMapping
    public Result list(){
        log.info("查询所有部门");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    //根据id删除部门
    @DeleteMapping
    public Result deleteById(@RequestParam(value = "id") Integer id){//从URL获取参数，请求参数与形参一致可省略
        log.info("根据id删除部门：{}",id);
        deptService.deleteById(id);
        return Result.success();
    }

    //添加部门
    @PostMapping
    public Result add(@RequestBody Dept dept){//获取前端请求的json参数，形参需与参数一致
        log.info("添加部门：{}",dept.getName());
        deptService.add(dept);
        return Result.success();
    }

    //根据id查询部门
    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){//获取路径参数，请求参数与形参一致可省略
        log.info("根据id查询部门:{}",id);
        Dept dept = deptService.selectById(id);
        return Result.success(dept);
    }

    //修改部门
    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改部门：{}",dept.getName());
        deptService.update(dept);
        return Result.success();
    }
}
