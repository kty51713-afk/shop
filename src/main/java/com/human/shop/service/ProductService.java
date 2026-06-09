package com.human.shop.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

public interface ProductService {
    void insertProduct(ProductVO productvo, MultipartFile[] files);

    List<ProductVO> getproductlist(ProductPageVO pagevo);

    void deleteproduct(int id);

    ProductVO selectbyid(int id);

    void updateproduct(ProductVO productvo);

    int getcount();
}
