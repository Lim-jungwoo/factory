# Factory Management Base

공장 운영 시스템의 기본 베이스입니다.

## 구조

- `backend`: Spring Boot API
- `frontend`: React + Vite 대시보드
- `docker-compose.yml`: PostgreSQL 실행

## DB 스키마 관리

- Flyway로 스키마를 관리합니다.
- 마이그레이션 파일 위치: `backend/src/main/resources/db/migration`
- 현재 초기 스키마: `V1__init_factory_schema.sql`
- JPA는 `ddl-auto: validate`로 동작해서, 스키마 생성/수정은 Flyway 기준으로만 진행됩니다.

## 실행 순서

1. PostgreSQL 실행
   - `docker compose up -d`
2. 백엔드 실행
   - `cd backend`
   - `./gradlew bootRun`
3. 프론트엔드 실행
   - `cd frontend`
   - `npm install`
   - `npm run dev`

## 기본 확인 주소

- Frontend: `http://localhost:5173`
- Backend API: `http://localhost:8080/api/health`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- PostgreSQL: `localhost:5433`
