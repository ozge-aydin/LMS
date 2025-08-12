package com.task.lms.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.task.lms.config.JacksonMaxDepth;
import com.task.lms.model.entity.Users;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;


public class GeneralUtils {

    public static final int MAX_OBJECT_DEPTH_ON_SERIALIZATION = 5;
    public static final String FILTER_ID = "DepthAwarePropertyFilter";

    public static String convertToJSON(Object obj) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_EMPTY);
        objectMapper.setFilterProvider(
                new SimpleFilterProvider().
                        addFilter(JacksonMaxDepth.DepthAwarePropertyFilter.FILTER_ID,
                                new JacksonMaxDepth.DepthAwarePropertyFilter(MAX_OBJECT_DEPTH_ON_SERIALIZATION)));
        objectMapper.registerModule(new SimpleModule() {
            @Override
            public void setupModule(SetupContext context) {
                super.setupModule(context);
                context.addBeanSerializerModifier(new JacksonMaxDepth.DepthAwareBeanSerializerModifier());
            }
        });
        return objectMapper.writeValueAsString(obj);
    }

    public static <T> boolean valueNullOrEmpty(final T value) {
        return value == null ||
                (value instanceof String && ((String) ((String) value).trim()).isEmpty()) ||
                (value instanceof Collection && ((Collection<?>) value).isEmpty()) ||
                (value instanceof byte[] && ((byte[]) value).length == 0);
    }


}
