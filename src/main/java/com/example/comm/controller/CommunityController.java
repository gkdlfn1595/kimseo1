package com.example.comm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.service.CommunityService;

import jakarta.servlet.http.HttpSession;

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
		if(communityService.LoginId(communityDTO.getCommunityLogin())) {
			redirectAttributes.addFlashAttribute("err", "아이디 비밀번호를 확인해주세요");
			return "redirect:/community/join";
			
		}
		
		communityService.join(communityDTO);
		return "/users/login";
		
	}
	
	@PostMapping("/join/check-id")
	public String checkId(CommunityDTO communityDTO, RedirectAttributes redirectAttributes) {
		String loginId = communityDTO.getCommunityLogin();
		if(loginId == null || loginId.trim().isEmpty()) {
			redirectAttributes.addFlashAttribute("errMsg", "아이디를 입력해주세요");
		}else if(communityService.LoginId(communityDTO.getCommunityLogin())) {
			redirectAttributes.addFlashAttribute("errMsg", "중복된 아이디입니다");
		}else {
			redirectAttributes.addFlashAttribute("msgOk", "사용가능한 아이디입니다");
		}
		
		redirectAttributes.addFlashAttribute("form", communityDTO);
		return "redirect:/community/join";
	}
	
	@PostMapping("/join/check-nick")
	public String checkNick(CommunityDTO communityDTO, RedirectAttributes redirectAttributes) {
		String Nickname = communityDTO.getCommunityNickname();
		if(Nickname == null || Nickname.trim().isEmpty()) {
			redirectAttributes.addFlashAttribute("errName", "닉네임을 입력해주세요");
		}else if(communityService.Nickname(communityDTO.getCommunityNickname())) {
			redirectAttributes.addFlashAttribute("errName", "중복된 닉네임입니다");
		} else {
			redirectAttributes.addFlashAttribute("nameOk", "사용 가능한 닉네임입니다");
		}

		redirectAttributes.addFlashAttribute("form", communityDTO);
		return "redirect:/community/join";
	}
	
	@GetMapping("/login")
	public String loginForm() {
		return "/users/login";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam("id") String login,
						@RequestParam("pw") String pwd,
						HttpSession session,
						RedirectAttributes redirectAttributes) {
		CommunityDTO communityLogin = communityService.login(login, pwd);
		session.setAttribute("loginMmeber", communityLogin);
		return "/semicommunity/list";
	}
	
}













