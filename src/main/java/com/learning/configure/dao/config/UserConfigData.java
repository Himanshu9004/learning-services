package com.learning.configure.dao.config;

import lombok.Data;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties(prefix = "config.data.user")
public class UserConfigData {
    private List<String> profileDataOptions;

    private List<String> socialLinkOptions;

    private List<String> topicOptions;
}
