package com.human.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.human.shop.service.AskboardService;
import com.human.shop.vo.AskboardVO;



@Controller
public class AskBoardController {

    @Autowired
    private AskboardService askboardservice;

    @GetMapping("/askboards")
    public String getaskboard(Model model) {
        List<AskboardVO> askboardlist = askboardservice.getAskboard();
        model.addAttribute("askboards", askboardlist);
        return "board/asklist";
    }

    @GetMapping("/askboards/write")
    public String getaskwrite() {
        return "board/askwrite";
    }

   
    @PostMapping("/askboards")
    public String postMethodName(@ModelAttribute AskboardVO askboardvo) {
        // 디버깅용 sysout 하나 구비해놓기
        System.out.println(askboardvo.toString());
        // 디버깅 성공 터미널에는 뜬다
        // 이제 이 객체를 db에 매핑으로 잘 전송만 하면 된다.
        askboardservice.insertAskboard(askboardvo);

        return "redirect:/askboards";
    }
   

}
