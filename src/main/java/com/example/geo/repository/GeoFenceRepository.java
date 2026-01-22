package com.example.geo.repository;

import com.example.geo.model.GeoFence;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;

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
}
