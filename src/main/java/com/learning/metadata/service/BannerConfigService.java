package com.learning.configure.service;

import com.learning.configure.dto.BannerRequest;
import com.learning.configure.dto.BannerConfigResponse;
import com.learning.configure.dao.entity.BannerConfig;
import com.learning.configure.dao.repository.BannerConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BannerConfigService {

    private final BannerConfigRepository repository;

    public List<BannerConfigResponse> getAllBanners() {
        return repository.findAll().stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    public BannerConfigResponse getBannerById(Integer id) {
        return repository.findById(id).map(this::convertToResponse).orElse(null);
    }

    public BannerConfigResponse createBanner(BannerRequest request) {
        BannerConfig entity = new BannerConfig();
        BeanUtils.copyProperties(request, entity);
        return convertToResponse(repository.save(entity));
    }

    public BannerConfigResponse updateBanner(Integer id, BannerRequest request) {
        return repository.findById(id).map(entity -> {
            BeanUtils.copyProperties(request, entity, "id", "createdAt");
            return convertToResponse(repository.save(entity));
        }).orElse(null);
    }

    public void deleteBanner(Integer id) {
        repository.deleteById(id);
    }

    public List<BannerConfigResponse> getActiveBanners() {
        LocalDateTime now = LocalDateTime.now();
        return repository.findAll().stream()
                .filter(banner -> Boolean.TRUE.equals(banner.getIsActive())
                        && banner.getStartTime().isBefore(now)
                        && (banner.getEndTime() == null || !banner.getEndTime().isBefore(now)))
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private BannerConfigResponse convertToResponse(BannerConfig entity) {
        BannerConfigResponse response = new BannerConfigResponse();
        BeanUtils.copyProperties(entity, response);
        return response;
    }
}
