package com.learning.configure.dao.repository;

import java.util.List;
import java.util.Optional;

import com.learning.configure.dao.entity.CohortCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortCategoryRepository extends JpaRepository<CohortCategory, Integer> {
    List<CohortCategory> findByBusinessId(Integer businessId);
    List<CohortCategory> findByCategoryId(Integer categoryId);
    List<CohortCategory> findByIsPopular(Boolean isPopular);
    Optional<CohortCategory> findBySlug(String slug);

    @Query("SELECT cc.id as cohortCategoryId, cc.businessId as businessId, cc.categoryId as categoryId, " +
            "cc.name as cohortCategoryName, cc.slug as cohortCategorySlug, cc.iconUrl as cohortCategoryIconUrl, " +
            "cc.description as cohortCategoryDescription, cc.isPopular as cohortCategoryIsPopular, " +
            "cs.id as cohortSubcategoryId, cs.subCategoryId as subCategoryId, cs.name as cohortSubcategoryName, " +
            "cs.slug as cohortSubcategorySlug, cs.iconUrl as cohortSubcategoryIconUrl, " +
            "cs.description as cohortSubcategoryDescription, cs.optionValue as cohortSubcategoryOptionValue, " +
            "cs.isPopular as cohortSubcategoryIsPopular " +
            "FROM CohortCategory cc " +
            "LEFT JOIN CohortSubcategory cs ON cs.cohortCategoryId = cc.id")
    List<CohortAggregatorView> findAllCohortCategoryWithSubcategories();

    @Query("SELECT cc.id as cohortCategoryId, cc.businessId as businessId, cc.categoryId as categoryId, " +
            "cc.name as cohortCategoryName, cc.slug as cohortCategorySlug, cc.iconUrl as cohortCategoryIconUrl, " +
            "cc.description as cohortCategoryDescription, cc.isPopular as cohortCategoryIsPopular, " +
            "cs.id as cohortSubcategoryId, cs.subCategoryId as subCategoryId, cs.name as cohortSubcategoryName, " +
            "cs.slug as cohortSubcategorySlug, cs.iconUrl as cohortSubcategoryIconUrl, " +
            "cs.description as cohortSubcategoryDescription, cs.optionValue as cohortSubcategoryOptionValue, " +
            "cs.isPopular as cohortSubcategoryIsPopular " +
            "FROM CohortCategory cc " +
            "LEFT JOIN CohortSubcategory cs ON cs.cohortCategoryId = cc.id " +
            "WHERE cc.id = :cohortCategoryId")
    List<CohortAggregatorView> findCohortCategoryWithSubcategoriesById(@Param("cohortCategoryId") Integer cohortCategoryId);
}

