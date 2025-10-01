package com.nationwide.nationwide_server.member;

import lombok.Data;

public class MemberResponseDTO {

    @Data
    public static class DetailDTO{
        private Long id;
        private String username;
        private String nickName;
        private String age;
        private Gender gender;
        private String phoneNumber;
        private String profileImage;
        private String createdAt;

        public DetailDTO(Member member) {
            this.id = member.getId();
            this.username = member.getUsername();
            this.nickName = member.getNickName();
            this.age = member.getAge();
            this.gender = member.getGender();
            this.phoneNumber = member.getPhoneNumber();
            this.profileImage = member.getProfileImage();
            this.createdAt = member.getTime();
        }
    }


    @Data
    public static class ListDTO{
        private Long id;
        private String nickName;
        private String phoneNumber;
        private String profileImage;
        private String createdAt;

        public ListDTO(Member member) {
            this.id = member.getId();
            this.nickName = member.getNickName();
            this.phoneNumber = member.getPhoneNumber();
            this.profileImage = member.getProfileImage();
            this.createdAt = member.getTime();
        }
    }
}
