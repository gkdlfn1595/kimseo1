 package com.example.comm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.comm.dto.CategoryDTO;
import com.example.comm.dto.PostDTO;
import com.example.comm.dto.VoteDTO;

@Mapper
public interface PostMapper {

	// 게시글 목록
	List<PostDTO> selectAll(@Param("keyword") String keyword,
							@Param("categoryId") String categoryId,
							@Param("offset") int offset,
							@Param("size") int size);
	// 게시글 이미지
	List<PostDTO> selectListImg();
	// 게시글 좋아요/싫어요
	List<VoteDTO> selectVoteId(@Param("voteId") int voteId);
	// 전체 게시글
	int selectCount(@Param("keyword") String keyword,
					@Param("categoryId") String categoryId);
	// 카테고리
	List<CategoryDTO> selectCategoryList();
	// 게시글 상세
	PostDTO selectById(@Param("postId") int postId);
	// 조회수 증가
	void updateHit(@Param("postId") int postId);
	// 게시글 추가
	void insertPost(PostDTO postDTO);
	// 게시글 수정
	void updatePost(PostDTO postDTO);
	// 게시글 삭제
	void deletePost(@Param("postId") int postId);
	
	
	
}
