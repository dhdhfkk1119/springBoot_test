package com.nationwide.nationwide_server.community;

import com.nationwide.nationwide_server.core.properties.UploadProperties;
import com.nationwide.nationwide_server.core.session.SessionUser;
import com.nationwide.nationwide_server.core.util.UploadFile;
import com.nationwide.nationwide_server.image.Image;
import com.nationwide.nationwide_server.image.ImageRepository;
import com.nationwide.nationwide_server.member.Member;
import com.nationwide.nationwide_server.member.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.Collections;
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

    // 게시물 작성하기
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

    // 게시물 페이징 및 검색 기능
    public Page<CommunityResponseDTO.ListDTO> getList(String keyWord,int page,int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<Community> community = communityRepository.findByKeyword(keyWord, pageable);
        return community.map(CommunityResponseDTO.ListDTO::new);
    }

    public CommunityResponseDTO.DetailDTO getDetail(SessionUser sessionUser,Long communityId){

        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Community community = community(communityId);
        List<String> imagesList = imageRepository.findByCommunityId(communityId);


        return new CommunityResponseDTO.DetailDTO(community,imagesList);
    }

    // 게시물 업데이트 
    @Transactional
    public void update(CommunityRequestDTO.UpdateDTO updateDTO,
                       SessionUser sessionUser,
                       Long communityId){
        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Community community = community(communityId); // 게시물 찾기

        if(!sessionUser.getId().equals(community.getMember().getId())){
            throw new RuntimeException("자신이 작성한 게시물만 수정 가능합니다");
        }

        try {
            List<Image> existingImages = imageRepository.findByCommunityListId(communityId);

            List<Long> keepIds = updateDTO.getKeepImageIds() != null ? updateDTO.getKeepImageIds() : Collections.emptyList();

            // 이미지가 이미 있다면 이미지 번호를 비교한다
            for (Image image : existingImages) {

                if (!keepIds.contains(image.getId())) {
                    uploadFile.deleteProfileImage(image.getImagePath(), uploadProperties.getCommunityDir());
                    imageRepository.delete(image);
                }
            }

            if (updateDTO.getImage() != null && updateDTO.getImage().length > 0) {
                List<String> newImagePaths = uploadFile.uploadImages(updateDTO.getImage(), uploadProperties.getCommunityDir());

                for(String imagePath : newImagePaths){
                    Image image = new Image();
                    image.setCommunity(community);
                    image.setImagePath(imagePath);
                    imageRepository.save(image);
                }
            }

            community.update(updateDTO);

            List<Image> finalImages = imageRepository.findByCommunityListId(communityId);

            if (finalImages.isEmpty()) {
                community.setImageThumbnailPath(null);
            } else {
                community.setImageThumbnailPath(finalImages.get(0).getImagePath());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    // 게시물 엔티티 값 리턴(반복 코드용)
    public Community community(Long communityId){
        return communityRepository.findById(communityId).orElseThrow(() -> new RuntimeException("해당 게시글을 찾을 수 없습니다"));
    }

    // 게시물 삭제 기능
    public void delete(SessionUser sessionUser,Long communityId){
        if(sessionUser == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Community community = community(communityId);
        
        if(!community.getMember().getId().equals(sessionUser.getId())){
            throw new RuntimeException("작성자만 삭제 가능합니다");
        }
        
        communityRepository.deleteById(community.getId());
    }
}
