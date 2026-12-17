package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CoummunityDTO {
	
	private int coummunityId;
	private String coummunityLogin; // 아이디
	private String coummunityName; // 이름
	private String coummunityNickname; // 닉네임
	private String coummunityPwd; // 비밀번호
	private String coummunityEmail; // 이메일
	private String coummunityImg; // 이미지
	private int coummunityView; // 출석일수 DEFAULT 0번부터 시작

}
