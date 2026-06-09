package com.human.shop.vo;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
public class ProductVO {

    // pro_id int primary key auto_increment
    private int proId;
    
    // pro_name varchar(10)
    private String proName;
    
    // pro_des varchar(50)
    private String proDes;
    
    // pro_cnt int
    private int proCnt;
    
    // pro_reg_date datetime default current_timestamp
    private LocalDateTime proRegDate;

    private List<ProductFileVO> productflist;
}
