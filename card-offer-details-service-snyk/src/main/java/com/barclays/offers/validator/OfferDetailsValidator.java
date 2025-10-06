package com.barclays.offers.validator;

import com.barclays.offers.config.offerDetailsSwaggerConfig;
import com.barclays.offers.exception.OffersInvalidRequestDataExceptioon;
import org.springframework.stereotype.Component;

import com.barclays.offers.model.OffersRequest;

@Component
public class OfferDetailsValidator {

	/**
	 * @param offersRequest
	 */
	public Object validateRequest(OffersRequest offersRequest) throws OffersInvalidRequestDataExceptioon {
	
		//TODO: This method is validate request data if validate request data is invalid then  
		//throw the user defined exception 
		return null;
	}

}
