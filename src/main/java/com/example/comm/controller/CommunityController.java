package com.example.comm.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.comm.dto.CommunityDTO;
import com.example.comm.service.CommunityService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/community")
public class CommunityController {
	@Autowired
	CommunityService communityService;
	
	// ────────────────────────────────────────────────
	// [GET] /community/join → 회원가입 페이지로 이동
	// ────────────────────────────────────────────────
	@GetMapping("/join")
	public String joinForm() {
		return "users/join"; // 앞에 / 를 붙이지 않는다 (jar 로 실행하면 템플릿을 못 찾는 경우가 있다)
	}

	// ────────────────────────────────────────────────
	// [POST] /community/join → 회원가입 처리
	//   아이디·이름·닉네임·비밀번호·이메일 → CommunityDTO 에 자동으로 담긴다 (input 의 name 과 필드 이름이 같으므로)
	//   pw2        : 비밀번호 확인 칸 (DTO 에 없는 값이라 따로 받는다)
	//   profileImg : <input type="file" name="profileImg"> 로 고른 프로필 이미지 (선택이라 required = false)
	// ────────────────────────────────────────────────
	@PostMapping("/join")
	public String join(CommunityDTO communityDTO,
					   @RequestParam("pw2") String pw2,
					   @RequestParam(name = "profileImg", required = false) MultipartFile profileImg,
					   Model model) {
		try {
			communityService.join(communityDTO, pw2, profileImg);
		} catch (IllegalArgumentException e) {
			// 중복 아이디/닉네임, 비밀번호 불일치, 이미지가 아닌 파일 → 가입 화면으로 돌아가 메시지 표시
			// redirect 가 아니라 화면을 바로 보여 주므로, 입력했던 값(form)을 그대로 다시 채워 줄 수 있다
			// (보안상 비밀번호와 파일은 다시 채우지 않는다)
			model.addAttribute("err", e.getMessage());
			model.addAttribute("form", communityDTO);
			return "users/join";
		}
		// 가입 성공 → 로그인 페이지로 redirect
		// (화면만 바로 보여 주면 새로고침 시 가입 요청이 한 번 더 전송되므로 redirect 를 쓴다)
		return "redirect:/community/login";
	}

	// ────────────────────────────────────────────────
	// [GET] /community/join/check-id?communityLogin=xxx → 아이디 중복 확인 (비동기)
	//   @ResponseBody : 화면(HTML) 대신 return 값 자체를 응답으로 보낸다
	//   Map 을 돌려주면 JSON 으로 바뀐다 → {"available": true, "message": "사용 가능한 아이디입니다."}
	//   join.html 의 fetch() 가 이 JSON 을 받아서 페이지 이동 없이 문구만 바꾼다
	// ────────────────────────────────────────────────
	@GetMapping("/join/check-id")
	@ResponseBody
	public Map<String, Object> checkId(@RequestParam(name = "communityLogin", required = false) String communityLogin) {
		Map<String, Object> result = new HashMap<>();
		if (communityLogin == null || communityLogin.trim().isEmpty()) {
			result.put("available", false);
			result.put("message", "아이디를 입력해주세요.");
		} else if (communityService.isLoginDuplicate(communityLogin)) {
			result.put("available", false);
			result.put("message", "이미 사용 중인 아이디입니다.");
		} else {
			result.put("available", true);
			result.put("message", "사용 가능한 아이디입니다.");
		}
		return result;
	}

	// ────────────────────────────────────────────────
	// [GET] /community/join/check-nick?communityNickname=xxx → 닉네임 중복 확인 (비동기)
	//   응답 형식은 check-id 와 같다 → {"available": true/false, "message": "..."}
	// ────────────────────────────────────────────────
	@GetMapping("/join/check-nick")
	@ResponseBody
	public Map<String, Object> checkNick(@RequestParam(name = "communityNickname", required = false) String communityNickname) {
		Map<String, Object> result = new HashMap<>();
		if (communityNickname == null || communityNickname.trim().isEmpty()) {
			result.put("available", false);
			result.put("message", "닉네임을 입력해주세요.");
		} else if (communityService.isNicknameDuplicate(communityNickname)) {
			result.put("available", false);
			result.put("message", "이미 사용 중인 닉네임입니다.");
		} else {
			result.put("available", true);
			result.put("message", "사용 가능한 닉네임입니다.");
		}
		return result;
	}
	
	// ────────────────────────────────────────────────
	// [GET] /community/login → 로그인 페이지로 이동
	// ────────────────────────────────────────────────
	@GetMapping("/login")
	public String loginForm() {
		return "users/login"; // 앞에 / 를 붙이지 않는다 (회원가입 view 와 같은 이유)
	}

	// ────────────────────────────────────────────────
	// [POST] /community/login → 로그인 처리
	//   id, pw : login.html 의 input name 과 같아야 한다
	//   실패하면 세션에 아무것도 넣지 않고, 로그인 화면으로 돌아가 메시지를 보여 준다
	// ────────────────────────────────────────────────
	@PostMapping("/login")
	public String login(@RequestParam(name = "id", required = false) String login,
						@RequestParam(name = "pw", required = false) String pwd,
						HttpSession session,
						Model model) {
		// 1) 빈 값 검사 (input 의 required 는 브라우저에서 건너뛸 수 있으므로 서버에서도 확인한다)
		if (login == null || login.trim().isEmpty() || pwd == null || pwd.isEmpty()) {
			model.addAttribute("err", "아이디, 비밀번호를 확인해 주세요.");
			model.addAttribute("loginId", login); // 입력했던 아이디는 다시 채워 준다
			return "users/login";
		}

		// 2) 아이디 + 비밀번호로 회원 조회 → 일치하는 회원이 없으면 null
		CommunityDTO communityLogin = communityService.login(login, pwd);
		if (communityLogin == null) {
			// 아이디가 틀렸는지 비밀번호가 틀렸는지는 알려 주지 않는다
			// (어느 쪽인지 알려 주면 "존재하는 아이디"를 알아내는 데 악용될 수 있다)
			model.addAttribute("err", "아이디, 비밀번호가 맞지 않습니다.");
			model.addAttribute("loginId", login);
			return "users/login";
		}

		// 3) 로그인 성공
		// 세션 key "loginMember" : fragments/layout.html 의 헤더가 ${session.loginMember} 로 로그인 여부를 확인한다
		session.setAttribute("loginMember", communityLogin);
		return "redirect:/post/list";
	}

	// ────────────────────────────────────────────────
	// [GET] /community/logout → 로그아웃
	//   헤더(fragments/layout.html)의 로그아웃 버튼이 이 주소로 연결된다
	// ────────────────────────────────────────────────
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		// 로그인된 회원 정보만 삭제 (setAttribute() 로 지정한 key 로 삭제)
		// session.invalidate() 를 쓰면 세션 전체가 무효화된다
		session.removeAttribute("loginMember");
		return "redirect:/community/login";
	}
	
	
	
}













