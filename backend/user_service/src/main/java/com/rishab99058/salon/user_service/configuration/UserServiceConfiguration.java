package com.rishab99058.salon.user_service.configuration;

import org.modelmapper.Condition;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserServiceConfiguration {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        Condition<?, ?> notNull = Conditions.isNotNull();
        modelMapper.getConfiguration().setPropertyCondition(notNull);

        return modelMapper;
    }
}
