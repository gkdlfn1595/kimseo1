package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PostCommentDTO {

	private int commentId;
	private String commentContent; // 댓글 내용
	private String commentDate; // 댓글 작성 날짜
	private int postId; // 어떤 게시글인지 받아오기(FK)
	private int communityId; // 어떤 회원인지 받아오기(FK)
	
}
