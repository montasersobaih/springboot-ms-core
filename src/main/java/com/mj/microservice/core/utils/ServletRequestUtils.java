package com.mj.microservice.core.utils;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.servlet.ServletRequest;

/**
 * @Project ms-core-framework
 * @Author Montaser.Sobaih
 * @Date 1/24/19
 */

public final class ServletRequestUtils {

    private ServletRequestUtils() {}

    public static Map<String, Object> getParameters(ServletRequest request) {
        Map<String, Object> extractedParameters = new HashMap<>();

        try {
            Enumeration<String> requestParameters = request.getParameterNames();

            while (requestParameters.hasMoreElements()) {
                String name = requestParameters.nextElement();
                String value = request.getParameter(name);

                if (Objects.nonNull(value)) {
                    extractedParameters.put(name, value);
                }
            }
        } catch (Exception ignored) {}

        return extractedParameters;
    }
}
