package com.ecommerce.sportscenter.service;

import com.ecommerce.sportscenter.model.BrandResponse;
import com.ecommerce.sportscenter.repository.BrandRepository;

import java.util.List;

public interface BrandService {
    List<BrandResponse> getAllBrands();
}
