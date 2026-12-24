package com.example.comm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.comm.dto.ImgingDTO;
import com.example.comm.dto.PostDTO;
import com.example.comm.mapper.ImgingMapper;
import com.example.comm.mapper.PostMapper;
import com.example.comm.util.FileStore;


@Service
public class ImgingService {
	// 최대 이미지 수
	public static final int MAX_IMAGE_COUNT = 10;
	
	@Autowired
	private ImgingMapper imgingMapper;
	
	@Autowired
	private PostMapper postMapper;
	
	@Autowired
	private FileStore fileStore;
	// 게시글 전체
	public List<PostDTO> getselectListImg(){
		return postMapper.selectListImg();
	}
	// 대표 이미지
	public ImgingDTO getselectImgId(int imgId) {
		return imgingMapper.selectImgId(imgId);
	}
	// 이미지 개수
	public List<ImgingDTO> getcountImgingId(int imgingId){
		return imgingMapper.countImgingId(imgingId);
	}
	
	
}
