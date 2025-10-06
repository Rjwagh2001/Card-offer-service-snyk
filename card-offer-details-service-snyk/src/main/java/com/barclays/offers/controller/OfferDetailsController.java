package com.barclays.offers.controller;

import com.barclays.offers.exception.OffersInvalidRequestDataExceptioon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigurationPackage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.service.IOffersService;
import com.barclays.offers.validator.OfferDetailsValidator;


@RestController
@RequestMapping("/v1")
public class OfferDetailsController {

	@Autowired
	OfferDetailsValidator offerDetailsValidator;
	@Autowired
	IOffersService offersService;
	
	

	/**  This method is used for getting all offers based on cardNumber
	 * Description 
	 * @param cardNum
	 * @param clientId
	 * @param channelId
	 * @param msgTs
	 * @param corelationId
	 * @param authToken
	 * @return
	 */
	@GetMapping("/offers/{cardnumber}")
	OffersResponse getOffers(@PathVariable("cardnumber") String cardNum,
			@RequestHeader(name= "clientId", required=false) String clientId,
			@RequestHeader(name= "channelId", required=false) String channelId,
			@RequestHeader(name= "msgTs", required=false) String msgTs,
			@RequestHeader(name= "corelationId", required=false) String corelationId,
			@RequestHeader(name= "authToken", required=false) String authToken ) throws OffersInvalidRequestDataExceptioon {
		
		
		OffersRequest offersRequest=new OffersRequest();
		offersRequest.setCardNum(cardNum);
		offersRequest.setClientId(clientId);
		offersRequest.setChannelId(channelId);
		offersRequest.setMsgTs(msgTs);
		offersRequest.setCorelationId(corelationId);
		offersRequest.setAuthToken(authToken);


		
		
		//Validate the request 
		offerDetailsValidator.validateRequest(offersRequest);
		
		//Prepare the request for service layer
		
		
		//call the service layer and get the response
		 OffersResponse offersResponse=offersService.getOffers(offersRequest);
		
		
		
		return offersResponse;
		
	}
	
	
	
	
}
