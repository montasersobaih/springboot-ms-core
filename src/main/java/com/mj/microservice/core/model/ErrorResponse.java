package com.mj.microservice.core.model;

import com.mj.microservice.core.exception.ServiceException;
import com.mj.microservice.core.utils.CommonContext;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class ErrorResponse {

    private String code;

    private String message;

    private String id;

    private String url;

    private List<Error> errors;

    private ErrorResponse(String code, String message, String id, String url, List<Error> errors) {
        this.code = code;
        this.message = message;
        this.id = id;
        this.url = url;
        this.errors = errors;
    }

    public ErrorResponse(ServiceException exception) {
        this.code = exception.getCategory().getCode();
        this.message = exception.getMessage();
        this.url = exception.getUrl();
        this.id = CommonContext.getRequestInfo().getRequestId();
        this.errors = exception.getErrors();
    }

    public static ErrorResponse from(ServiceException exception) {
        return new ErrorResponse(
                exception.getCategory().getCode(),
                exception.getMessage(),
                null, // CommonContext.getRequestInfo().getRequestId(),
                exception.getUrl(),
                exception.getErrors()
        );
    }
}
