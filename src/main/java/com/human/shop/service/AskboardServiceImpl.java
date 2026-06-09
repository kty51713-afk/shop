package com.human.shop.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.human.shop.mapper.AskboardMapper;
import com.human.shop.vo.AskboardVO;

    @Service
    public class AskboardServiceImpl implements AskboardService {
        @Autowired
        private AskboardMapper askboardmapper;
        
        @Override
        public List<AskboardVO> getAskboard() {
            return askboardmapper.selectAskboard(); 
        }
        
        @Override
        public void insertAskboard(AskboardVO askboardvo) {
            askboardmapper.insertAskboard(askboardvo); 
        }
    }


   
        
    
    

    
