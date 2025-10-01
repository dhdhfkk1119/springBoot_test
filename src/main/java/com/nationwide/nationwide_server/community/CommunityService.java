package com.nationwide.nationwide_server.community;

import com.nationwide.nationwide_server.core.properties.UploadProperties;
import com.nationwide.nationwide_server.core.session.SessionUser;
import com.nationwide.nationwide_server.core.util.UploadFile;
import com.nationwide.nationwide_server.image.Image;
import com.nationwide.nationwide_server.image.ImageRepository;
import com.nationwide.nationwide_server.member.Member;
import com.nationwide.nationwide_server.member.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommunityService {
    private final CommunityRepository communityRepository;
    private final ImageRepository imageRepository;
    private final MemberService memberService;
    private final UploadFile uploadFile;
    private final UploadProperties uploadProperties;

    @Transactional
    public void save(CommunityRequestDTO.SaveDTO saveDTO, SessionUser sessionUser){

        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Member member = memberService.findByUserId(sessionUser.getId()); // 유저 찾기
        Community community = saveDTO.toEntity();
        community.setMember(member);
        try {

            List<String> imagePaths = uploadFile.uploadImages(saveDTO.getImage(), uploadProperties.getCommunityDir());

            if (!imagePaths.isEmpty()) {
                community.setImageThumbnailPath(imagePaths.get(0));
            }

            // 이미지 저장
            for(String imagePath : imagePaths){
                Image image = new Image();
                image.setCommunity(community);
                image.setImagePath(imagePath);
                imageRepository.save(image);
            }
            
            communityRepository.save(community);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CommunityResponseDTO.ListDTO> getList(){

        List<Community> community = communityRepository.findAll();
        return community.stream().map(CommunityResponseDTO.ListDTO::new).toList();
    }

    public CommunityResponseDTO.DetailDTO getDetail(SessionUser sessionUser,Long communityId){

        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Community community = community(communityId);
        List<String> imagesList = imageRepository.findByCommunityId(communityId);


        return new CommunityResponseDTO.DetailDTO(community,imagesList);
    }


    public Community community(Long communityId){
        return communityRepository.findById(communityId).orElseThrow(() -> new RuntimeException("해당 게시글을 찾을 수 없습니다"));
    }
}
