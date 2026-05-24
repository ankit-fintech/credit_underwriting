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
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.nio.charset.StandardCharsets;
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

            // Extract Request JSON Body
            String requestJson = "";
            if (request instanceof ContentCachingRequestWrapper requestWrapper) {
                byte[] buf = requestWrapper.getContentAsByteArray();
                if (buf.length > 0) {
                    requestJson = new String(buf, StandardCharsets.UTF_8);
                }
            }

            // Extract Response JSON Body
            String responseJson = "";
            if (response instanceof ContentCachingResponseWrapper responseWrapper) {
                byte[] buf = responseWrapper.getContentAsByteArray();
                if (buf.length > 0) {
                    responseJson = new String(buf, StandardCharsets.UTF_8);
                }
            }

            // Save metadata alongside the actual JSON contents
            log.setRequestBody(requestJson.isEmpty() ? "URI: " + request.getRequestURI() : requestJson);
            log.setResponseBody(ex != null ? "Exception: " + ex.getMessage() : (responseJson.isEmpty() ? "Status: " + response.getStatus() : responseJson));

            apiLogRepository.save(log);
        }
    }
}
