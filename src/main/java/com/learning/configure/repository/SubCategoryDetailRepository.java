package com.learning.configure.repository;

import com.learning.configure.entity.SubCategoryDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryDetailRepository extends JpaRepository<SubCategoryDetailEntity, Integer> {
    List<SubCategoryDetailEntity> findBySubCategoryId(Integer subCategoryId);
}

