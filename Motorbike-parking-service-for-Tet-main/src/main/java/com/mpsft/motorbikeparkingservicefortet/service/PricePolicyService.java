package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.entity.PricePolicy;
import java.util.List;
import java.util.Optional;

public interface PricePolicyService {
    List<PricePolicy> findAll();
    Optional<PricePolicy> findById(Integer id);
    PricePolicy save(PricePolicy pricePolicy);
    void deleteById(Integer id);
}
