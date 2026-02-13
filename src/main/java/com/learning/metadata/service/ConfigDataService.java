package com.learning.configure.service;

import com.learning.configure.dao.config.StateCityData;
import com.learning.configure.dao.config.UserConfigData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ConfigDataService {

  @Autowired private UserConfigData appConfigData;
  @Autowired private StateCityData stateCityData;

  public Map<String, Object> profileConfigOptions() {
    Map<String, Object> options = new HashMap<>();
    options.put("profileDataOptions", appConfigData.getProfileDataOptions());
    options.put("socialLinkOptions", appConfigData.getSocialLinkOptions());
    options.put("topicOptions", appConfigData.getTopicOptions());
    options.put("stateCityData", stateCityData.getStateCity());
    return options;
  }
}
