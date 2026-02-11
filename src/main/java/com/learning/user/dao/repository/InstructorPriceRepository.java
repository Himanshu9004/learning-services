package com.learning.user.dao.repository;

import com.learning.user.dao.entity.InstructorPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorPriceRepository extends JpaRepository<InstructorPrice, Long> {
}
