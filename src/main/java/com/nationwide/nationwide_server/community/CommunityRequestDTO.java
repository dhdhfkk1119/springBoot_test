package com.nationwide.nationwide_server.community;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class CommunityRequestDTO {

    @Data
    public static class SaveDTO{
        private String title;
        private String content;
        private MultipartFile[] image;

        public Community toEntity(){
            return Community.builder()
                    .title(title)
                    .content(content)
                    .build();
        }
    }


    @Data
    public static class UpdateDTO{
        private String title;
        private String content;
        private MultipartFile[] image;
        private List<Long> keepImageIds;
    }
}
