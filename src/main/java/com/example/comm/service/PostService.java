package com.example.comm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.comm.dto.PostDTO;
import com.example.comm.mapper.PostMapper;

@Service
public class PostService {

	@Autowired
	PostMapper PostMapper;
	
	// 게시글 목록
	public List<PostDTO> getPostList(String keyword, int offset, int size){
		return PostMapper.selelctAll(keyword, offset, size);
	}
	
	// 게시글 개수
	public int getCount(String keyword) {
		return PostMapper.selectCount(keyword);
	}
	
	// 게시글 등록
	public void insertPost(PostDTO dto) {
		PostMapper.insertPost(dto);
	}
	
	
	
}
