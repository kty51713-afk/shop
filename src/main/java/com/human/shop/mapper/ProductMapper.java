package com.human.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

@Mapper
public interface ProductMapper {
    public void insertProduct(ProductVO productvo);
    
    List<ProductVO> getProductlist(ProductPageVO pagevo);

    void deleteProduct(int id);

    ProductVO selectbyid(int id);

    void updateProduct(ProductVO productvo);

    int getcount();
}
