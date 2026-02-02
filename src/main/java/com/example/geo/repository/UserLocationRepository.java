package com.example.geo.repository;

import com.example.geo.model.UserLocation;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;

import java.util.List;

@Repository
public interface UserLocationRepository extends JpaRepository<UserLocation, Long> {

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO user_locations(user_id, location, updated_at)
        VALUES (:userId, ST_GeomFromText(:location, 4326), NOW())
        ON CONFLICT (user_id)
        DO UPDATE SET
            location = EXCLUDED.location,
            updated_at = NOW()
    """, nativeQuery = true)
    void insertLocation(@Param("userId") Long userId,
                        @Param("location") String location);

    @Query(value = """
        SELECT ST_Contains(f.fence, u.location)
        FROM geo_fences f, user_locations u
        WHERE f.id = :fenceId
          AND u.user_id = :userId
    """, nativeQuery = true)
    Boolean isUserInsideFence(@Param("userId") Long userId,
                              @Param("fenceId") Long fenceId);

    @Query(value = """
    SELECT user_id, ST_AsText(location)
    FROM user_locations
""", nativeQuery = true)
    List<Object[]> findAllAsText();

    @Query(value = """
    SELECT user_id, ST_AsText(location)
    FROM user_locations
    WHERE user_id = :id
""", nativeQuery = true)
    Object findByUserIdAsText(@Param("id") Long id);

}
