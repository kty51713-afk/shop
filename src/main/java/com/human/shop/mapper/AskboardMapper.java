package com.human.shop.mapper; // 본인 패키지 경로 유지

import com.human.shop.vo.AskboardVO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AskboardMapper {
    
    void insertAskboard(AskboardVO askboardvo);
    
    List<AskboardVO> selectAskboard();
    
}
