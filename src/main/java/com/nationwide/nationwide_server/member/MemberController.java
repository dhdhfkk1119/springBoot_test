package com.nationwide.nationwide_server.member;

import com.nationwide.nationwide_server.core.session.SessionUser;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {
    private final MemberService memberService;

    private final HttpSession httpSession;

    @GetMapping("/save-form")
    public String saveForm(Model model,MemberRequestDTO.SaveDTO saveDTO){
        model.addAttribute("saveDto",saveDTO);
        return "member/member-form";
    }

    @PostMapping("/save")
    public String save(MemberRequestDTO.SaveDTO saveDTO){
        memberService.save(saveDTO);
        return "redirect:/";
    }

    @GetMapping("/login-form")
    public String loginForm(Model model,MemberRequestDTO.LoginDTO loginDTO){
        model.addAttribute("loginDto",loginDTO);
        return "member/member-login-form";
    }

    @PostMapping("/login")
    public String login(MemberRequestDTO.LoginDTO loginDTO){
        Member member = memberService.Login(loginDTO);
        SessionUser sessionUser = SessionUser.fromUser(member);
        httpSession.setAttribute("sessionUser",sessionUser); // 해당 유저 담아주기
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout() {
        httpSession.invalidate();
        return "redirect:/";
    }
}
