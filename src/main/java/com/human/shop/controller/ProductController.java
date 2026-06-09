package com.human.shop.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.human.shop.service.ProductService;
import com.human.shop.vo.ProductFileVO;
import com.human.shop.vo.ProductPageVO;
import com.human.shop.vo.ProductVO;

import lombok.AllArgsConstructor;




@Controller
@AllArgsConstructor
public class ProductController {

    //@Autowired
    private ProductService productservice;
    
    @GetMapping("/product/list")
    public String getproductlist(Model model, @ModelAttribute ProductPageVO pagevo
    ) {
        List<ProductVO> productlist = productservice.getproductlist(pagevo);
        
        int totalcount=productservice.getcount();
        pagevo.pageInfo(totalcount);

        model.addAttribute("productList", productlist);
        model.addAttribute("pageVO", pagevo);
        for(ProductVO f:productlist){
            System.out.println(f.getProductflist());
        }
        
        return "/product/list";
    }

    @GetMapping("/product/register")
    public String registerproduct() {
        return "/product/register";
    }
    
    @PostMapping("/product/register")
    public String postMethodName(@ModelAttribute ProductVO productvo,
        @RequestParam("files") MultipartFile[] files
    ) {
        productservice.insertProduct(productvo,files);
        
        return "redirect:/product/list";
    }

    //삭제도 생성해보자고
    @GetMapping("/product/delete/{id}/{page}")
    public String deleteById(@PathVariable("id") int id, @PathVariable("page") int page) {
        productservice.deleteproduct(id);
        System.out.println("삭제:"+ page);
        return "redirect:/product/list?page={page}";
    }
    
    @GetMapping("/product/edit/{id}")
    public String editById(@PathVariable("id") int id, Model model) {
        model.addAttribute("product", productservice.selectbyid(id));
        return "/product/edit";
    }
    
    @PostMapping("/product/update")
    public String updateproduct(@ModelAttribute ProductVO productvo) {
        productservice.updateproduct(productvo);
        return "redirect:/product/list";
    }
    
    

    
}
