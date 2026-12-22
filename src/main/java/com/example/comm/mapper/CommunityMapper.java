package com.example.comm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.comm.dto.CommunityDTO;

@Mapper
public interface CommunityMapper {

	//회원 등록
	void insertCommunity(CommunityDTO CommunityDTO);
	
	//회원 아이디 중복확인
	int cunByLogin(@Param("communityLogin") String communityLogin);
	
	//회원 닉네임 중복확인
	int cunByNickname(@Param("communityNickname") String communityNickname);
	
	//로그인
	CommunityDTO selectByIdAndPwd(@Param("login") String login,
									@Param("pwd") String pwd);
	
	// 회원 이미지는 별도 메서드 없이 insertCommunity 의 COMMUNITY_IMG 로 함께 저장한다

//	//회원 수정
//	void updateCommunity(@Param("communityId") int communityId);
	
	
	
	
	
}
