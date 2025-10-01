package com.nationwide.nationwide_server.member;

import com.nationwide.nationwide_server.core.util.TimeUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "member_tb")
@Builder
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String nickName;

    private String password;
    private String age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String phoneNumber;
    private String profileImage;

    @CreationTimestamp
    private Timestamp createdAt;

    public String getTime(){
        return TimeUtil.TimeStampFormat(createdAt);
    }
}
