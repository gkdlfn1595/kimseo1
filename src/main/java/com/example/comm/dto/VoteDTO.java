package com.example.comm.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VoteDTO {

	private int voteId;
	private String voteType; // 좋아요/싫어요
	private int communityId; // 어떤 회원이 투표했는지 확인(FK)
	private int postIdl; // 어떤 게시글에 투표하였는지 확인(FK)
	
}
