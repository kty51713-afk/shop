package com.human.shop.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.human.shop.mapper.ProductFileMapper;
import com.human.shop.mapper.ProductMapper;
import com.human.shop.util.FileUploadUtil;
import com.human.shop.vo.ProductFileVO;
import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService{
    //@Autowired
    private ProductMapper productmapper;
    private ProductFileMapper productfilemapper;

    @Override
    public void insertProduct(ProductVO productvo, MultipartFile[] files) {
        productmapper.insertProduct(productvo);
        //product의 아이디를 갖고온다
        int productId=productvo.getProId();
        //그 다음으로는 사진 저장할 위치 선정
        String savePath = "c:/productpics";
        //이미지에 대한 정보를 저장해보자
        List<ProductFileVO> proFiles = FileUploadUtil.saveproductFiles(files, savePath);
        //이제 포문에서 f로 이미지 정보를 모두 뽑아보자
        for(ProductFileVO f:proFiles){
            f.setProId(productId);

            productfilemapper.insertFile(f);
        }

    }

    @Override
    public List<ProductVO> getproductlist(ProductPageVO pagevo) {
        return productmapper.getProductlist(pagevo);
    }

    @Override
    public void deleteproduct(int id) {
        productmapper.deleteProduct(id);
    }

    @Override
    public ProductVO selectbyid(int id) {
        ProductVO produtvo = productmapper.selectbyid(id);
        List<ProductFileVO> flist = productfilemapper.findByProductId(id);
        
        return produtvo;
    }

    @Override
    public void updateproduct(ProductVO productvo) {
        productmapper.updateProduct(productvo);
    }

    @Override
    public int getcount() {
        return productmapper.getcount();
    }

}
