package com.barclays.offers.service;

import org.springframework.stereotype.Service;

import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;


public interface IOffersService{
	

	OffersResponse getOffers(OffersRequest offersRequest);

}
