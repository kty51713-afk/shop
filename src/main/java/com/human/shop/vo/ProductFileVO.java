package com.human.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class ProductFileVO {
    private Long id;
    private int proId;
    private String originalName;
    private String savedName;
    private String filePath;
    private Long fileSize;
}
