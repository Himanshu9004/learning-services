package com.learning.configure.dao.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Setter
@Getter
@Configuration
@ConfigurationProperties()
public class StateCityData {

    private List<State> stateCity;

    @Setter
    @Getter
    public static class State {
        private String name;
        private List<String> cities;

    }
}
