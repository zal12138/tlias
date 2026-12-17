package com.monica.mapper;

import com.monica.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface EmpExprMapper {
    //添加员工经历
    void insertBatch(List<EmpExpr> exprList);
}
