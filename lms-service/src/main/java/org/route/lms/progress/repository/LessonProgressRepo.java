package org.route.lms.progress.repository;

import org.route.lms.progress.entity.LessonProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonProgressRepo extends JpaRepository<LessonProgress, Long> {
}
