package com.nationwide.nationwide_server.community;

import com.nationwide.nationwide_server.core.util.TimeUtil;
import com.nationwide.nationwide_server.member.Member;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "community_tb")
public class Community {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    private String title;
    private String content;

    private String imageThumbnailPath;

    @CreationTimestamp
    private Timestamp createdAt;

    public String getTime(){
        return TimeUtil.TimeStampFormat(createdAt);
    }

    public void update(CommunityRequestDTO.UpdateDTO updateDTO){
        this.title = updateDTO.getTitle();
        this.content = updateDTO.getContent();
    }

}
