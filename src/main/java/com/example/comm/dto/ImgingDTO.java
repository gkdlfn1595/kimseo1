package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ImgingDTO {

	private int imgingId;
	private String imgingImg; // 이미지
	private String imgingSave; // 저장 이미지
	private String imgingOrder; // 이미지 순서
	private int postId; // 어떤 게시글에 넣을지(FK)
	
}
