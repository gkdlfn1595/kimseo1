package com.example.comm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.service.CommunityService;

@Controller
@RequestMapping("/community")
public class CommunityController {
	@Autowired
	CommunityService communityService;
	
//	회원 가입 페이지로 이동
	@GetMapping("/join")
	public String joinForm() {
		return "/users/join";
		
	}
	
	@PostMapping("/join")
	public String join(CommunityDTO communityDTO, RedirectAttributes redirectAttributes) {
		if(communityService.isLogin(communityDTO.getCommunityLogin())) {
			redirectAttributes.addFlashAttribute("errMsg", "중복된 아이디입니다");
			return "redirect:/community/join";
			
		}
		
		communityService.join(communityDTO);
		return "redirect:/community/login";
		
	}
	
	

}
