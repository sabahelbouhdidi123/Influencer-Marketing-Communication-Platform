package com.example.InfluenceurMarque.repository;
import com.example.InfluenceurMarque.entity.UserProfile;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends GenericRepository<UserProfile> {
    @Query(value = "SELECT * FROM user_profile WHERE email = :email", nativeQuery = true)
    UserProfile findUserProfileByEmail(@Param("email") String email);
}
