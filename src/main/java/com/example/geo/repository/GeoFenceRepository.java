package com.example.geo.repository;

import com.example.geo.model.GeoFence;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;

import java.util.List;

@Repository
public interface GeoFenceRepository extends JpaRepository<GeoFence, Long> {

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO geo_fences(name, fence)
        VALUES (:name, ST_GeomFromText(:fence, 4326))
    """, nativeQuery = true)
    void insertFence(@Param("name") String name,
                     @Param("fence") String fence);

    @Query(value = """
    SELECT id, name, ST_AsText(fence)
    FROM geo_fences
""", nativeQuery = true)
    List<Object[]> findAllAsText();

    @Query(value = """
    SELECT id, name, ST_AsText(fence)
    FROM geo_fences
    WHERE id = :id
""", nativeQuery = true)
    Object findByIdAsText(@Param("id") Long id);

}
