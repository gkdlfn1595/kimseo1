package com.example.comm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
	
	public List<PostDTO> getselectListImg(){
		return PostMapper.selectListImg();
	}
	
}
