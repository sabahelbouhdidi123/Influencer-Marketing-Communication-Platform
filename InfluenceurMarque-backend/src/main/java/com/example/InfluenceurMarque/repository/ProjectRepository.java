package com.example.InfluenceurMarque.repository;
import com.example.InfluenceurMarque.entity.Project;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends GenericRepository<Project> {
    List<Project> findByPartnerId(Long partnerId);
}
