package com.example.comm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.dto.PostDTO;
import com.example.comm.service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/post")
public class PostController {

	@Autowired
	PostService postService;
	
	// 게시글 목록
	@GetMapping("/list")
	public String List(Model model,
							@RequestParam(name="keyword", defaultValue="") String keyword,
							@RequestParam(name="c", defaultValue="") String category,
							@RequestParam(name="page", defaultValue= "1") int page) {
		
		int size = 10;
		int offset = (page - 1) * size;
		
		List<PostDTO> postList = postService.getPostList(keyword, category, offset, size);
		
		int postCount = postService.getCount(keyword, category);
		int postPages = (int)Math.ceil((double)postCount / size);
		
		if(postPages == 0) {
			postPages = 1;
		}
		
		model.addAttribute("postList", postList);
		model.addAttribute("keyword", keyword);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", postPages);
		model.addAttribute("category", category);
		
		return "/semicommunity/list";
	}
	// 게시글 폼
	@GetMapping("/create")
	public String createForm(HttpSession session, Model model) {
		if(session.getAttribute("loginMember") == null) {
			return "redirect:/community/login";
		}
		model.addAttribute("categoryList", postService.getCategoryList());
		return "/semicommunity/create";
	}
	// 게시글 작성
	@PostMapping("/create")
	public String listForm(PostDTO postDTO, HttpSession session) {
		CommunityDTO login = (CommunityDTO)session.getAttribute("loginMember");
		if(login == null) {
			return "redirect:/community/login";
		}
		
		postDTO.setCommunityId(login.getCommunityId());
		postService.insertPost(postDTO);
		
		return "redirect:/post/list";
		
	}
	
	
	
	
}
