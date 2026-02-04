package com.example.schedule.service;

import com.example.schedule.dto.CreateCommentRequest;
import com.example.schedule.dto.CreateCommentResponse;
import com.example.schedule.entity.Comment;
import com.example.schedule.repository.CommentRepository;
import com.example.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final ScheduleRepository scheduleRepository; // 일정 존재 확인용

    @Transactional
    public CreateCommentResponse create(Long scheduleId, CreateCommentRequest request) {

        // 1) 일정이 실제로 존재하는지 확인 (없으면 댓글 달 수 없음)
        if (!scheduleRepository.existsById(scheduleId)) {
            throw new IllegalArgumentException("일정이 없습니다.");
        }

        // 2) 해당 일정의 댓글 개수 제한 (최대 10개)
        long count = commentRepository.countByScheduleId(scheduleId);
        if (count >= 10) {
            throw new IllegalArgumentException("댓글은 일정당 최대 10개까지만 작성할 수 있습니다.");
        }

        // 3) DTO(request) -> Entity(Comment)로 변환
        Comment comment = new Comment(
                scheduleId,
                request.getContent(),
                request.getWriterName(),
                request.getPassword()
        );

        // 4) 저장
        Comment saved = commentRepository.save(comment);

        // 5) Entity -> Response DTO (비밀번호 제외)
        return new CreateCommentResponse(
                saved.getId(),
                saved.getScheduleId(),
                saved.getContent(),
                saved.getWriterName(),
                saved.getCreatedAt(),   // BaseEntity에 있음
                saved.getUpdatedAt()
        );
    }
}

