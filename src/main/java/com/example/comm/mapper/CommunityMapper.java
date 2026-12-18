package com.example.comm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.comm.dto.CommunityDTO;

@Mapper
public interface CommunityMapper {

	//회원 등록
	void insertCommunity(CommunityDTO CommunityDTO);
	
//	// 회원 수정
//	void updateCommunity(@Param("communityId") int communityId);
	
	
	
	
	
}
