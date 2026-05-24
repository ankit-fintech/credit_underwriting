package com.ankitbharadwaj.creditunderwriting.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "API_LOGS")
public class ApiLogs {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String apiKey;
    @Column(length = 5000) private String requestBody;
    @Column(length = 5000) private String responseBody;
    private LocalDateTime timestamp;
    private int httpStatus;

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setHttpStatus(int httpStatus) {
        this.httpStatus = httpStatus;
    }
}
