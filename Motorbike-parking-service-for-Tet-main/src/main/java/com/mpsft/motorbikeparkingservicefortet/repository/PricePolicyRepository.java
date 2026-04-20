package com.mpsft.motorbikeparkingservicefortet.repository;

import com.mpsft.motorbikeparkingservicefortet.entity.PricePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PricePolicyRepository extends JpaRepository<PricePolicy, Integer> {
    // Tìm chính sách giá có hiệu lực tại thời điểm hiện tại
    @Query("SELECT p FROM PricePolicy p WHERE p.effectiveFrom <= :now AND (p.effectiveTo >= :now OR p.effectiveTo IS NULL)")
    Optional<PricePolicy> findActivePolicy(LocalDateTime now);
}
