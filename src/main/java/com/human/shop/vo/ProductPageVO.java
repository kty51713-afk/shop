package com.human.shop.vo;


import lombok.Getter;   
import lombok.Setter;   
import lombok.ToString; 

@Getter
@Setter
@ToString
public class ProductPageVO {
    private int page=1; // 클라이언트가 요청한 페이지
    private int size=10;    // 가져올 글의 수
    private int totalCount; // 게시판의 전체글의 수
    
    private int offset; // 가져올 글의 시작위치
    private int totalPage;  // 전체 페이지 수
    private int pageBlock=5;  // 하나의 블록에 출력할 페이지 수=10

    //페이지 그룹의 시작과 끝 변수
    private int startPage;
    private int endPage;
    
    //페이지 이동
    private boolean prev;
    private boolean next;

    public int getOffset(){
        offset = (page-1)*size;
        return offset;
    }
    
    public void pageInfo(int totalCount){
        this.totalCount=totalCount;
        this.totalPage= (int)Math.ceil((double)totalCount/size);

        int halfBlock = pageBlock/2;

        this.endPage = page+halfBlock;
        this.startPage = page-halfBlock;

        if(startPage<1){
            startPage=1;
        }
        if(page<3){
            endPage=5;
        }

        if(endPage > totalPage){
            endPage = totalPage;
        }
        this.prev = startPage > 1; // 1보다 크면 이전 페이지가 있다.
        this.next = endPage < totalPage; // endPage가 totalPage보다 작으면 다음 페이지가 있다.
    }
        
}
