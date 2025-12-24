package com.app.user.global.interceptor;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalResponseAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {
        return true; // intercept ALL responses
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response) {

        // For Error Responses from Controllers
        if (body instanceof Map<?, ?> map && map.containsKey("status")) {
            Object message = map.get("message");
            return ApiResponse.error(
                    message != null ? message.toString() : "Error"
            );
        }

        // To avoid double wrapping
        if (body instanceof ApiResponse<?>) {
            return body;
        }

        // Handle String responses separately
        if (body instanceof String) {
            return JsonUtil.toJson(ApiResponse.success(body));
        }

        return ApiResponse.success(body);
    }
}
