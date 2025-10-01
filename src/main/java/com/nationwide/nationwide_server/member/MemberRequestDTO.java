package com.nationwide.nationwide_server.member;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

public class MemberRequestDTO {

    @Data
    public static class SaveDTO{
        private String username;
        private String nickName;
        private String password;
        private String rePassword;
        private String age;
        private Gender gender;
        private String phoneNumber;
        private MultipartFile profileImage;

        public Member toEntity(String imagePath){
            return Member.builder()
                    .username(this.username)
                    .nickName(this.nickName)
                    .password(this.password)
                    .age(this.age)
                    .gender(this.gender)
                    .phoneNumber(this.phoneNumber)
                    .profileImage(imagePath)
                    .build();
        }
    }

    @Data
    public static class LoginDTO{
        private String username;
        private String password;
    }
}
