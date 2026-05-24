package com.ankitbharadwaj.creditunderwriting.interceptor;

import com.ankitbharadwaj.creditunderwriting.entity.ApiKeys;
import com.ankitbharadwaj.creditunderwriting.entity.ApiLogs;
import com.ankitbharadwaj.creditunderwriting.repository.ApiKeyRepository;
import com.ankitbharadwaj.creditunderwriting.repository.ApiLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import java.time.LocalDateTime;

@Component
public class ApiSecurityInterceptor implements HandlerInterceptor {

    @Autowired
    private ApplicationContext context;


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Extract key from header
        ApiKeyRepository apiKeyRepository = context.getBean(ApiKeyRepository.class);
        String incomingKey = request.getHeader("X-API-KEY");

        if (incomingKey == null || !apiKeyRepository.findById(incomingKey).isPresent()) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.getWriter().write("Unauthorized: Invalid or missing API Key.");
            return false;
        }

        // Store metadata in request scope to access later during the logging phase
        request.setAttribute("startTime", LocalDateTime.now());
        request.setAttribute("validatedKey", incomingKey);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        ApiLogRepository apiLogRepository = context.getBean(ApiLogRepository.class);
        String apiKey = (String) request.getAttribute("validatedKey");
        LocalDateTime timestamp = (LocalDateTime) request.getAttribute("startTime");

        if (timestamp != null) {
            ApiLogs log = new ApiLogs();
            log.setApiKey(apiKey != null ? apiKey : "UNAUTHORIZED_ATTEMPT");
            log.setTimestamp(timestamp);
            log.setHttpStatus(response.getStatus());

            log.setRequestBody("URI: " + request.getRequestURI() + " | Method: " + request.getMethod());
            log.setResponseBody(ex != null ? "Exception: " + ex.getMessage() : "Status: " + response.getStatus());

            apiLogRepository.save(log);
        }
    }
}
