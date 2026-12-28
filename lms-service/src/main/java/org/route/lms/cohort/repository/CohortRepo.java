package org.route.lms.cohort.repository;

import org.route.lms.cohort.entity.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CohortRepo extends JpaRepository<Cohort, Long> {
}
