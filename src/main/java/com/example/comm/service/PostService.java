package com.example.comm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.comm.dto.CategoryDTO;
import com.example.comm.dto.PostDTO;
import com.example.comm.mapper.PostMapper;

@Service
public class PostService {

	@Autowired
	PostMapper PostMapper;
	
	// 게시글 목록
	public List<PostDTO> getPostList(String keyword, String categoryId, int offset, int size){
		return PostMapper.selectAll(keyword, categoryId, offset, size);
	}
	
	// 게시글 개수
	public int getCount(String keyword, String categoryId) {
		return PostMapper.selectCount(keyword, categoryId);
	}
	
	// 게시글 등록
	public void insertPost(PostDTO dto) {
		PostMapper.insertPost(dto);
	}
	
	// 카테고리
	public List<CategoryDTO> getCategoryList(){
		return PostMapper.selectCategoryList();
	}
	
}
