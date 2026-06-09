package com.human.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.human.shop.service.MemberService;
import com.human.shop.vo.MemberVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberservice;

    @PostMapping("/members")
    public String join(@ModelAttribute MemberVO membervo) {
        memberservice.join(membervo);
        return "redirect:/";
    }
    
}
