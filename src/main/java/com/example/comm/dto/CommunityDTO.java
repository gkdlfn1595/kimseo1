package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CommunityDTO {
	
	private int communityId;
	private String communityLogin; // 아이디
	private String communityName; // 이름
	private String communityNickname; // 닉네임
	private String communityPwd; // 비밀번호
	private String communityEmail; // 이메일
	private String communityImg; // 이미지
	private int communityView; // 출석일수 DEFAULT 0번부터 시작

}
