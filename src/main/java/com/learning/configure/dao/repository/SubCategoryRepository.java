package com.learning.configure.dao.repository;

import com.learning.configure.dao.entity.SubCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategoryEntity, Integer> {
    List<SubCategoryEntity> findByCategoryId(Integer categoryId);
    List<SubCategoryEntity> findByBusinessId(Integer businessId);
}

