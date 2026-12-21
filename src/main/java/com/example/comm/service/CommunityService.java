package com.example.comm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.mapper.CommunityMapper;

@Service
public class CommunityService {

	@Autowired
	CommunityMapper communityMapper;
//	회원 등록
	public void join(CommunityDTO dto) {
		communityMapper.insertCommunity(dto);
	}
	// 아이디 중복확인
	public boolean LoginId(String communityLogin) {
		return communityMapper.cunByLogin(communityLogin) > 0;
	}
	// 닉네임 중복확인
	public boolean Nickname(String communityNickname) {
		return communityMapper.cunByNickname(communityNickname) > 0;
	}
	
	// 로그인
	public CommunityDTO login(String login, String pwd) {
		return communityMapper.selectByIdAndPwd(login,pwd);
	}
	
}
