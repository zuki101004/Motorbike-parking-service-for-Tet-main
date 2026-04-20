package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.entity.PricePolicy;
import com.mpsft.motorbikeparkingservicefortet.repository.PricePolicyRepository;
import com.mpsft.motorbikeparkingservicefortet.service.PricePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PricePolicyServiceImpl implements PricePolicyService {

    @Autowired
    private PricePolicyRepository pricePolicyRepository;

    @Override
    public List<PricePolicy> findAll() {
        return pricePolicyRepository.findAll();
    }

    @Override
    public Optional<PricePolicy> findById(Integer id) {
        return pricePolicyRepository.findById(id);
    }

    @Override
    public PricePolicy save(PricePolicy pricePolicy) {
        return pricePolicyRepository.save(pricePolicy);
    }

    @Override
    public void deleteById(Integer id) {
        pricePolicyRepository.deleteById(id);
    }
}
