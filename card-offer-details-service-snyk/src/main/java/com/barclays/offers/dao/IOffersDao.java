package com.barclays.offers.dao;

import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;

public interface IOffersDao {
	
    OffersDaoResponse getOffers(OffersDaoRequest offersDaoRequest );
}
