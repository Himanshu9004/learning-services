package com.learning.configure.dao.repository;

import java.util.List;
import java.util.Optional;

import com.learning.configure.dao.entity.CohortSubcategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortSubcategoryRepository extends JpaRepository<CohortSubcategory, Integer> {
    List<CohortSubcategory> findByCohortCategoryId(Integer cohortCategoryId);
    List<CohortSubcategory> findBySubCategoryId(Integer subCategoryId);
    List<CohortSubcategory> findByIsPopular(Boolean isPopular);
    Optional<CohortSubcategory> findBySlug(String slug);
}

