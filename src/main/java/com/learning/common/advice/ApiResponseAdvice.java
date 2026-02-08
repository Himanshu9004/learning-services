package com.learning.common.advice;

import com.learning.common.constant.Constants;
import com.learning.common.domain.AppApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Objects;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@ControllerAdvice
public class ApiResponseAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(@org.springframework.lang.NonNull MethodParameter returnType, @org.springframework.lang.NonNull Class<? extends HttpMessageConverter<?>> converterType) {
        // Skip advice for byte[] responses or other specific types
        return !(returnType.getParameterType() == byte[].class || returnType.getParameterType() == Void.TYPE);
    }

    @Override
    public Object beforeBodyWrite(Object body, @org.springframework.lang.NonNull MethodParameter returnType, @org.springframework.lang.NonNull MediaType selectedContentType, @org.springframework.lang.NonNull Class<? extends HttpMessageConverter<?>> selectedConverterType, @org.springframework.lang.NonNull ServerHttpRequest request, @org.springframework.lang.NonNull ServerHttpResponse response) {
        // Wrap the response body in ApiResponse if it's not already
        if (body instanceof AppApiResponse || body instanceof ResponseEntity) {
            return body;
        }

        // Retrieve the current HTTP response
        HttpServletResponse servletResponse = ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getResponse();
        if (servletResponse != null && servletResponse.getStatus() != HttpServletResponse.SC_OK) {
            return body; // Do not wrap non-200 responses
        }

        // Exclude specific endpoints or response types
        String path = request.getURI().getPath();
        if (body instanceof String || path.startsWith("/public/health")) {
            return body; // Do not wrap String responses or specific endpoints
        }

        // Handle void return type
        if (body == null && returnType.getParameterType().equals(Void.TYPE)) {
            return null; // Do not wrap void responses
        }

        return AppApiResponse.builder()
                .data(body)
                .resultCode(Constants.API_RESULT_SUCCESS) // Assuming 0 indicates success
                .build();
    }
}
