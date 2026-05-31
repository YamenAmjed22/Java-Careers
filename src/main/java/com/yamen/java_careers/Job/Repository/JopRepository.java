package com.yamen.java_careers.Job.Repository;

import com.yamen.java_careers.Job.Entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JopRepository extends JpaRepository<Job, Long> {
}
