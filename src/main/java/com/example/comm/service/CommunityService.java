package com.example.comm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.mapper.CommunityMapper;

@Service
public class CommunityService {

	@Autowired
	CommunityMapper communirtyMapper;
//	회원 등록
	public void join(CommunityDTO dto) {
		communirtyMapper.insertCommunity(dto);
	}
	// 아이디 중복확인
	public boolean isLogin(String communityLogin) {
		return communirtyMapper.cunByLogin(communityLogin) > 0;
	}
	
	
	
}
