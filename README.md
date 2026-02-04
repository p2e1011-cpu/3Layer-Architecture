*AI의 도움을 (살짝?) 받았습니다.

기술 스택
Java 17
Spring Data JPA
MySQL
Lombok

프로젝트 구조
com.example.schedule
- controller
- service
- repository
- entity
- dto

3Layer Architecture 적용

구조를 사용하는 이유 
- 역할 분리
각 계층이 하나의 책임만 가지도록 설계하여 코드의 가독성과 유지보수성을 높입니다.
- 유지보수성 향상
비즈니스 로직 변경 시 Service만 수정하면 되며, DB 구조 변경 시 Entity/Repository만 수정하면 됩니다.
- 테스트 용이성
각 계층을 독립적으로 테스트할 수 있습니다.

계층별 역할
Controller - HTTP 요청/응답 처리
Service - 비즈니스 로직 처리
Repository - DB 접근
Entity - DB 테이블 구조
DTO - 요청/응답 데이터 전달

Lv1. 일정 생성
POST/schedules
- 일정 제목, 내용, 작성자명, 비밀번호 저장
- 작성일/수정일 자동 생성(JPA Auditing)
- 비밀번호는 응답에 포함하지 않음

Lv2. 일정 조회
전체 조회 GET/schedules
- 작성자명으로 필터 가능
- 수정일 기준 내림차순 정렬
단건 조회 GET/schedules/{id}
- 일정 단건 조회

Lv3. 일정 수정 PUT /schedules/{id}
- 수정 가능 필드: 제목, 작성자명
- 비밀번호 일치 시에만 수정 가능

Lv4. 일정 삭제 DELETE /schedules/{id}
- 비밀번호 일치 시에만 삭제 가능 

Lv5. 댓글 생성 POST /schedules/{id}/comments
- 일정에 댓글 작성
- 댓글 최대 10개 제한
- 비밀번호 응답 제외

Lv6. 일정 단건 조회 업그레이드 GET/schedules/{id}
- 일정 단건 조회 시 해당 일정의 댓글 목록 포함
- 일정과 댓글 모두 비밀번호 응답 제외

Lv7. 입력값 검증
일정 제목 - 최대 30자
일정 내용 - 최대 200자
댓글 내용 - 최대 100자
작성자명 - 필수
비밀번호 - 필수

핵심 설계 원칙 요약
- Controller는 DTO만 사용
- Service에서 Entity 생성 및 수정
- Repository는 Entity만 저장/조회
- 비즈니스 규칙은 Service에서 처리
- 데이터 무결성은 Entity(DB 제약)에서 처리

프로젝트 목표 
Spring Boot와 JPA를 활용한 RESTful API 설계와 계층 분리 구조 이해를 목표로 하며,
실무에서 사용되는 CURD 구조를 그대로 학습하는 것을 목표로 합니다.