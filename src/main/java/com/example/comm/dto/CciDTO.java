package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CciDTO {

	private int cciId;
	private String cciDate; // 출석날짜
	private int communityId; // 어떤 회원이 출석했는지(FK)
	
}
