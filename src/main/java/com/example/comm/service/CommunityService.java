package com.example.comm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.mapper.CommunityMapper;
import com.example.comm.util.FileStore;

@Service
public class CommunityService {

	@Autowired
	CommunityMapper communityMapper;

	// 프로필 이미지를 폴더에 저장/삭제하는 도우미 (util/FileStore)
	@Autowired
	FileStore fileStore;

	// ────────────────────────────────────────────────
	// [회원 등록] 입력값 검사 → 프로필 이미지 저장 → COMMUNITY 1행 INSERT
	//   문제가 있으면 IllegalArgumentException 을 던져서 Controller 가 화면에 메시지를 보여 주게 한다
	//   @Transactional : 중간에 RuntimeException 이 나면 DB 작업을 전부 취소(ROLLBACK)
	// ────────────────────────────────────────────────
	@Transactional
	public void join(CommunityDTO dto, String pw2, MultipartFile profileImg) {

		// 1) 서버에서 한 번 더 검사한다
		//    화면(JS)의 중복 확인은 개발자 도구 등으로 건너뛸 수 있으므로, 최종 검사는 반드시 서버에서 한다
		if (isLoginDuplicate(dto.getCommunityLogin())) {
			throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
		}
		if (isNicknameDuplicate(dto.getCommunityNickname())) {
			throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
		}
		if (dto.getCommunityPwd() == null || !dto.getCommunityPwd().equals(pw2)) {
			throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
		}

		// 2) 프로필 이미지 처리 (선택 사항)
		//    파일을 고르지 않아도 브라우저는 "빈 파일"을 보내므로 isEmpty() 로 걸러 낸다
		String savedName = null;
		if (profileImg != null && !profileImg.isEmpty()) {
			if (!fileStore.isImage(profileImg)) {
				throw new IllegalArgumentException("이미지 파일(jpg, jpeg, png, gif, webp)만 올릴 수 있습니다.");
			}
			savedName = fileStore.storeFile(profileImg); // 폴더에 저장하고 새 이름(UUID.확장자)을 받는다
		}
		// 이미지를 안 골랐으면 null 그대로 → DB 의 COMMUNITY_IMG 는 NULL
		dto.setCommunityImg(savedName);

		// 3) DB INSERT
		try {
			communityMapper.insertCommunity(dto);
		} catch (RuntimeException e) {
			// INSERT 가 실패하면(예: 동시에 같은 아이디로 가입 → UNIQUE 위반) DB 는 ROLLBACK 되지만
			// 폴더에 저장한 파일은 되돌릴 수 없으므로 직접 지워 준다
			if (savedName != null) {
				fileStore.deleteFile(savedName);
			}
			throw e; // 예외를 다시 던져서 @Transactional 이 ROLLBACK 하게 한다
		}
	}

	// 아이디 중복확인 : 같은 아이디가 1개 이상 있으면 true(중복)
	public boolean isLoginDuplicate(String communityLogin) {
		return communityMapper.cunByLogin(communityLogin) > 0;
	}

	// 닉네임 중복확인 : 같은 닉네임이 1개 이상 있으면 true(중복)
	public boolean isNicknameDuplicate(String communityNickname) {
		return communityMapper.cunByNickname(communityNickname) > 0;
	}

	// 로그인
	public CommunityDTO login(String login, String pwd) {
		return communityMapper.selectByIdAndPwd(login,pwd);
	}

}
