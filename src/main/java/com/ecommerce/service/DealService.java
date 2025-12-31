package com.ecommerce.service;

import com.ecommerce.model.Deal;

import java.util.List;

public interface DealService {
    List<Deal> getDeals();

    Deal createDeal(Deal deal) throws Exception;

    Deal updateDeal(Deal deal, Long id) throws Exception;

    void deleteDeal(Long id) throws Exception;
}
