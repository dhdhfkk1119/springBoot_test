package com.nationwide.nationwide_server.community;

import com.nationwide.nationwide_server.image.Image;
import com.nationwide.nationwide_server.member.Member;
import com.nationwide.nationwide_server.member.MemberResponseDTO;
import lombok.Data;
import java.util.List;

public class CommunityResponseDTO {

    @Data
    public static class DetailDTO{
        private Long id;
        private String title;
        private String content;
        private MemberResponseDTO member;
        private List<String> imagePath; // 이미지 경로
        private String createdAt;

        public DetailDTO(Community community, List<String> image){
            this.id = community.getId();
            this.title = community.getTitle();
            this.content = community.getContent();
            this.imagePath = image;
            this.createdAt = community.getTime();
        }
    }

    @Data
    public static class ListDTO{
        private Long id;
        private String title;
        private String content;
        private String thumbnail; // 이미지 경로
        private String createdAt;

        public ListDTO(Community community){
            this.id = community.getId();
            this.title = community.getTitle();
            this.content = community.getContent();
            this.thumbnail = community.getImageThumbnailPath();
            this.createdAt = community.getTime();
        }
    }
}
