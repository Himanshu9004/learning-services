package com.learning.configure.dao.repository;

import com.learning.configure.dao.entity.BusinessEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusinessRepository extends JpaRepository<BusinessEntity, Integer> {

    @Query("SELECT b.id as businessId, b.name as businessName, b.label as businessLabel, b.type as businessType, " +
            "c.id as categoryId, c.name as categoryName, c.label as categoryLabel, c.type as categoryType, " +
            "s.id as subCategoryId, s.name as subCategoryName, s.label as subCategoryLabel " +
            "FROM CategoryEntity c JOIN BusinessEntity b ON c.businessId = b.id " +
            "LEFT JOIN SubCategoryEntity s ON s.categoryId = c.id " +
            "WHERE b.isActive = true")
    List<BusinessAggregatorView> findAllBusinessCategorySubcategory();

    @Query("SELECT b.id as businessId, b.name as businessName, b.label as businessLabel, b.type as businessType, " +
            "c.id as categoryId, c.name as categoryName, c.label as categoryLabel, c.type as categoryType, " +
            "s.id as subCategoryId, s.name as subCategoryName, s.label as subCategoryLabel " +
            "FROM CategoryEntity c JOIN BusinessEntity b ON c.businessId = b.id " +
            "LEFT JOIN SubCategoryEntity s ON s.categoryId = c.id " +
            "WHERE b.isActive = true AND b.id = :businessId")
    List<BusinessAggregatorView> findBusinessCategorySubcategoryByBusinessId(@Param("businessId") Integer businessId);
}
