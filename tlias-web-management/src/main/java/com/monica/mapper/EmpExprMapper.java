package com.monica.mapper;

import com.monica.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    //添加员工经历
    void insertBatch(List<EmpExpr> exprList);

    //批量删除员工经历信息
    void deleteByEmpIds(List<Integer> empIds);
}
