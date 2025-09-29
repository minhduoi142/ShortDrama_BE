package com.example.phimnganchill.repository;

import com.example.phimnganchill.model.Episode;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode, Integer> {
    Page<Episode> findByMovie_id(int movieId, Pageable pageable);
}
