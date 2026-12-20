package com.monica.controller;

import com.monica.pojo.Emp;
import com.monica.pojo.EmpQueryParam;
import com.monica.pojo.PageResult;
import com.monica.pojo.Result;
import com.monica.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;

    //分页查询
    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询：{}",empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    //添加员工
    @PostMapping
    public Result add(@RequestBody Emp emp){
        log.info("添加员工:{}",emp);
        empService.add(emp);
        return Result.success();
    }

    //批量删除员工
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("批量删除员工：{}",ids);
        empService.delete(ids);
        return Result.success();
    }

    //根据id查询员工
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询员工:{}",id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    //修改员工信息
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息:{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
