package com.human.shop.service;

import java.util.List;

import com.human.shop.vo.AskboardVO;


public interface AskboardService {

    List<AskboardVO> getAskboard();

    void insertAskboard(AskboardVO askboardvo);

}
