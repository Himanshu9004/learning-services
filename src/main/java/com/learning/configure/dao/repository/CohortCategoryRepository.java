package com.learning.configure.dao.repository;

import java.util.List;
import java.util.Optional;

import com.learning.configure.dao.entity.CohortCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortCategoryRepository extends JpaRepository<CohortCategory, Integer> {
    List<CohortCategory> findByBusinessId(Integer businessId);
    List<CohortCategory> findByCategoryId(Integer categoryId);
    List<CohortCategory> findByIsPopular(Boolean isPopular);
    Optional<CohortCategory> findBySlug(String slug);
}

