package com.example.comm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
							@RequestParam("keyword") String keyword,
							@RequestParam("page") int page) {
		
		int size = 10;
		int offset = (page - 1) * size;
		
		List<PostDTO> postList = postService.getPostList(keyword, offset, size);
		
		int postCount = postService.getCount(keyword);
		int postPages = (int)Math.ceil((double)postCount / size);
		
		if(postPages == 0) {
			postPages = 0;
		}
		
		model.addAttribute("boardList", postList);
		model.addAttribute("keyword", keyword);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", postPages);
		
		return "/users/list";
	}
	// 게시글 폼
	@GetMapping("/create")
	public String createForm(HttpSession session) {
		if(session.getAttribute("login") == null) {
			return "redirect:/community/login";
		}
		
		return "/post/create";
	}
	
	
	
}
