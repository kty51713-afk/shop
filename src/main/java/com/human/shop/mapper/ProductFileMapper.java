package com.human.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.ProductFileVO;

@Mapper
public interface ProductFileMapper {
    void insertFile(ProductFileVO f);

    List<ProductFileVO> findByProductId(int proId);
}
