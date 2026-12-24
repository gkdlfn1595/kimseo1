package com.example.comm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.comm.dto.ImgingDTO;

@Mapper
public interface ImgingMapper {

	// 이미지 전체 불러오기
	List<ImgingDTO> selectImgingId(@Param("imgingId") int imgingId);
	
	// 이미지 번호 조회
	ImgingDTO selectImgId(@Param("imgId") int imgId);
	
	// 게시글 이미지 개수
	List<ImgingDTO> countImgingId(@Param("imgingId") int imgingId);
	
	// 이미지 없으면 0
	int selectByImgingId(@Param("imgingId") int imgingId);
	
	// 이미지 저장
	void insertImg(ImgingDTO imging);
	
	// 이미지 삭제
	void deleteImg(@Param("imgId") int imgId);
	
}
