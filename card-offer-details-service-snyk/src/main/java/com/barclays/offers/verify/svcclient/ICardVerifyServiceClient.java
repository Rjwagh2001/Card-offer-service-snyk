package com.barclays.offers.verify.svcclient;

import org.springframework.stereotype.Service;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResposne;


public interface ICardVerifyServiceClient {

	
	 CardVerifyResposne cardVerify(CardVerifyRequest cardVerifyRequest);
}
