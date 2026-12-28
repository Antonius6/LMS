package org.route.lms.course.repository;

import org.route.lms.course.entity.CourseTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseTagRepo extends JpaRepository<CourseTag, Long> {
}
