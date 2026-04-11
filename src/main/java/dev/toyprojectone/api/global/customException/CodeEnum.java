package dev.toyprojectone.api.global.customException;

public enum CodeEnum {
    // [서버 계열]
    // --- 2xx : 성공 ---
    SERVER_OK(200, "요청 성공", "server"),

    // --- 4xx : 클라이언트 오류 ---
    SERVER_BAD_REQUEST(400, "잘못된 요청", "server"),
    SERVER_UNAUTHORIZED(401, "인증 필요", "server"),

    // --- 5xx : 서버 오류 ---
    SERVER_INTERNAL_ERROR(500, "서버 내부 오류", "server"),
    SERVER_TIMEOUT(504, "서버 타임아웃", "server"),

    // [DB 계열 - PostgreSQL + JPA]
    // --- 2xx : 성공 ---
    DB_OK(200, "DB 처리 성공", "postgresql/jpa"),

    // --- 4xx : 데이터 문제 ---
    DB_NOT_FOUND(404, "데이터 없음", "jpa"),
    DB_CONSTRAINT_ERROR(400, "제약 조건 위반", "postgresql"),

    // --- 5xx : DB 오류 ---
    DB_CONNECTION_FAIL(500, "DB 연결 실패", "postgresql"),
    DB_QUERY_FAIL(500, "쿼리 실행 실패", "jpa"),
    DB_TRANSACTION_FAIL(500, "트랜잭션 실패", "jpa"),

    // [인프라 계열 - Redis / MongoDB / Kafka]
    // --- 2xx : 성공 ---
    INFRA_OK(200, "인프라 처리 성공", "infra"),

    // --- 5xx : Redis ---
    REDIS_FAIL(500, "Redis 오류", "redis"),

    // --- 5xx : MongoDB ---
    MONGO_FAIL(500, "MongoDB 오류", "mongodb"),

    // --- 5xx : Kafka ---
    KAFKA_PRODUCE_FAIL(500, "Kafka 발행 실패", "kafka"),
    KAFKA_CONSUME_FAIL(500, "Kafka 소비 실패", "kafka");

    // 필드
    private final int code;        // 2xx, 4xx, 5xx 구분
    private final String message;  // 설명
    private final String source;   // 발생 위치 (server, redis 등)

    CodeEnum(int code, String message, String source) {
        this.code = code;
        this.message = message;
        this.source = source;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getSource() {
        return source;
    }
}