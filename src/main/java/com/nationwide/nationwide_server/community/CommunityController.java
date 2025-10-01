package com.nationwide.nationwide_server.community;

import com.nationwide.nationwide_server.core.session.SessionUser;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;

    @GetMapping("/")
    public String communityList(Model model){
        List<CommunityResponseDTO.ListDTO> dtoList = communityService.getList();
        model.addAttribute("communityList",dtoList);
        return "index";
    }

    @GetMapping("/community/{communityId}")
    public String communityDetail(Model model, HttpSession httpSession,@PathVariable("communityId") Long communityId){
        SessionUser sessionUser = (SessionUser) httpSession.getAttribute("sessionUser");
        CommunityResponseDTO.DetailDTO detailDTO = communityService.getDetail(sessionUser,communityId);
        model.addAttribute("community",detailDTO);
        return "community/community-detail";
    }

    @GetMapping("/community/write-form")
    public String communitySaveFrom(HttpSession httpSession,CommunityRequestDTO.SaveDTO saveDTO,Model model){
        SessionUser sessionUser = (SessionUser) httpSession.getAttribute("sessionUser");
        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }
        model.addAttribute("saveDto",saveDTO);
        return "community/community-form";
    }

    @PostMapping("/community/write")
    public String communitySave(HttpSession httpSession,CommunityRequestDTO.SaveDTO saveDTO,Model model){
        SessionUser sessionUser = (SessionUser) httpSession.getAttribute("sessionUser");
        communityService.save(saveDTO,sessionUser);
        return "redirect:/";
    }

}
