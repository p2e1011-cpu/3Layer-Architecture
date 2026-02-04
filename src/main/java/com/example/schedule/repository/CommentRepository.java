package com.example.schedule.repository;

import com.example.schedule.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    long countByScheduleId(Long scheduleId); // 10개 제한 체크용
    List<Comment> findAllByScheduleId(Long scheduleId); // 일정 ID로 댓글 전부 조회
}
