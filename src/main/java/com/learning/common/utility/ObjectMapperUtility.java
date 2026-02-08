package com.learning.common.utility;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.stereotype.Component;

@Component
public final class ObjectMapperUtility {

  private static final ModelMapper modelMapper = new ModelMapper();

  public static <S, T> T map(S source, Class<T> targetClass) {
    if (source == null) {
      return null;
    }
    return modelMapper.map(source, targetClass);
  }

  public static <T> T mapNonNullProperties(Object src, Class<T> targetClass) {
    if (src == null || targetClass == null) {
      throw new IllegalArgumentException("Source and target class must not be null");
    }
    try {
      T target = targetClass.getDeclaredConstructor().newInstance();
      return (T) mapNonNullProperties(src, target);
    } catch (Exception e) {
      throw new RuntimeException("Error while mapping properties", e);
    }
  }

  public static Object mapNonNullProperties(Object src, Object target) {
    if (Objects.isNull(src) || Objects.isNull(target)) return target;
    BeanWrapper srcWrapper = new BeanWrapperImpl(src);
    Set<String> nullPropertyNames = new HashSet<>();

    for (var propertyDescriptor : srcWrapper.getPropertyDescriptors()) {
      String propertyName = propertyDescriptor.getName();
      Object propertyValue = srcWrapper.getPropertyValue(propertyName);
      if (propertyValue == null) {
        nullPropertyNames.add(propertyName);
      }
    }
    String[] ignoreProperties = nullPropertyNames.toArray(new String[0]);
    BeanUtils.copyProperties(src, target, ignoreProperties);
    return target;
  }
}
