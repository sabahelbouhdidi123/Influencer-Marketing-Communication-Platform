package com.example.InfluenceurMarque.repository;
import com.example.InfluenceurMarque.entity.Contract;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContractRepository extends GenericRepository<Contract> {
    @Query("SELECT c FROM Contract c " +
            "WHERE c.influencer.id = :userId " +
            "OR c.project.partner.id = :userId")
    List<Contract> findByInfluencerIdOrProjectPartnerId(@Param("userId") Long userId);
}
