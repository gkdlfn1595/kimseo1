package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PostDTO {
	
	private int postId;
	private String postTitle; // 게시글 제목
	private String postContent; // 게시글 내용
	private int postView; // 조회수 0부터 시작
	private String postDate; // 작성일자
	private int communityId; // 어떤 회원인지 받아오기(FK)
	private int categoryId;

}
