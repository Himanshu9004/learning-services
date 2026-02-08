package com.learning.configure.repository;

import com.learning.configure.entity.BannerConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BannerConfigRepository extends JpaRepository<BannerConfig, Integer> {
}
