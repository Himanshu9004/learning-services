package com.learning.payment.service;

import com.learning.payment.entity.CouponEntity;
import com.learning.payment.dto.CouponDTO;
import com.learning.payment.repository.CouponRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CouponService {
    private final CouponRepository repository;

    public CouponService(CouponRepository repository) {this.repository = repository;}

    public CouponDTO createOrUpdate(CouponDTO dto) {
        if (dto.getCode() == null || dto.getCode().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "coupon code required");
        }
        CouponEntity existing = repository.findByCode(dto.getCode()).orElse(null);
        if (existing == null) {
            CouponEntity entity = new CouponEntity();
            copyNonNull(dto, entity);
            entity.setCreatedAt(LocalDateTime.now());
            repository.save(entity);
            CouponDTO out = new CouponDTO();
            BeanUtils.copyProperties(entity, out);
            return out;
        } else {
            copyNonNull(dto, existing);
            repository.save(existing);
            CouponDTO out = new CouponDTO();
            BeanUtils.copyProperties(existing, out);
            return out;
        }
    }

    public CouponDTO getByCode(String code) {
        CouponEntity entity = repository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "coupon not found"));
        CouponDTO out = new CouponDTO();
        BeanUtils.copyProperties(entity, out);
        return out;
    }

    public List<CouponDTO> listAll() {
        return repository.findAll().stream().map(e -> {
            CouponDTO d = new CouponDTO();
            BeanUtils.copyProperties(e, d);
            return d;
        }).collect(Collectors.toList());
    }

    public void deleteByCode(String code) {
        CouponEntity entity = repository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "coupon not found"));
        repository.delete(entity);
    }

    private void copyNonNull(CouponDTO src, CouponEntity dest) {
        if (src.getCode() != null) dest.setCode(src.getCode());
        if (src.getScope() != null) dest.setScope(src.getScope());
        if (src.getBusinessId() != null) dest.setBusinessId(src.getBusinessId());
        if (src.getCategoryId() != null) dest.setCategoryId(src.getCategoryId());
        if (src.getSubCategoryId() != null) dest.setSubCategoryId(src.getSubCategoryId());
        if (src.getCourseId() != null) dest.setCourseId(src.getCourseId());
        if (src.getBatchId() != null) dest.setBatchId(src.getBatchId());
        if (src.getDiscountType() != null) dest.setDiscountType(src.getDiscountType());
        if (src.getDiscountValue() != null) dest.setDiscountValue(src.getDiscountValue());
        if (src.getMaxDiscountAmount() != null) dest.setMaxDiscountAmount(src.getMaxDiscountAmount());
        if (src.getMinOrderAmount() != null) dest.setMinOrderAmount(src.getMinOrderAmount());
        if (src.getStartDate() != null) dest.setStartDate(src.getStartDate());
        if (src.getExpiryDate() != null) dest.setExpiryDate(src.getExpiryDate());
        if (src.getUsageLimitPerUser() != null) dest.setUsageLimitPerUser(src.getUsageLimitPerUser());
        if (src.getTotalUsageLimit() != null) dest.setTotalUsageLimit(src.getTotalUsageLimit());
        if (src.getTimesUsed() != null) dest.setTimesUsed(src.getTimesUsed());
        if (src.getIsActive() != null) dest.setIsActive(src.getIsActive());
    }
}

