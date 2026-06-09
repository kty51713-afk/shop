package com.human.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;

//매퍼의 역할 : 데이터베이스 작업을 하는 역할
@Mapper
public interface BoardMapper {
    public void insertBoard(BoardVO boardvo);
    
    List<BoardVO> selectBoardList(PageVO pagevo);
    //삭제요청 - 삭제하겠다. id를 조건으로 
    void deleteById(Long id);
    
    //id로 튜플 하나 가져오자
    BoardVO getBoardById(Long id);

    //수정 매퍼 만들기
    void updateById(BoardVO boardvo);

    //튜플 수 갖고오기
    int getCount();

}

