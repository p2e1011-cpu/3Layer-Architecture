package com.example.schedule.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "comments")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Comment extends BaseEntity {
    // Comment 테이블의 기본키 (댓글 고유 ID)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // 어떤 일정에 달린 댓글인지 (일정 ID 저장)
    private Long scheduleId;

    // 댓글 내용
    @Column(length = 100, nullable = false)
    private String content;

    // 작성자명
    @Column(nullable = false)
    private String writerName;

    // 비밀번호(응답에 절대 포함 X, DB에만 저장)
    @Column(nullable = false)
    private String password;

    // 생성 시 필요한 값들을 한 번에 받는 생성자
    public Comment(Long scheduleId, String content, String writerName, String password) {
        this.scheduleId = scheduleId;
        this.content = content;
        this.writerName = writerName;
        this.password = password;
    }
}
