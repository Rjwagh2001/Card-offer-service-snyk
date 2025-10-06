package com.barclays.offers.service;

import com.barclays.offers.dao.MOffersDaoImpl;
import com.barclays.offers.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.dao.IOffersDao;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.verify.svcclient.ICardVerifyServiceClient;

@Component
public class OffersServiceImpl implements IOffersService{
	
	@Autowired
	IEnrollmentServiceClient enrollmentServiceClient;
	
	@Autowired
	ICardVerifyServiceClient cardVerifyServiceClient;
	
	@Autowired
	IOffersDao offersDao;
	
	@Autowired
	OffersRequestBuilder requestBuilder;
	
	@Autowired
	OffersResponseBuilder responseBuilder;

	public OffersResponse getOffers(OffersRequest offersRequest) {

	    //get the request from controller layer

		 //prepare the requestbuilder  for cardVerify request object :Convert offerRequest to CardVerifyRequest
		 CardVerifyRequest cardVerifyRequest =requestBuilder.buildCardVerifyRequest(offersRequest);
		 //call the cardVerifyServiceClient passing cardVerifyRequest and get the CardVerifyResposne response
		 CardVerifyResposne cardVerifyResposne= cardVerifyServiceClient.cardVerify(cardVerifyRequest);


		//Prepare the requestBuilder for enrollmentRequest using offersRequest :convert offerRequest to EnrollmentRequest
		EnrollmentRequest enrollmentRequest=requestBuilder.buildEnrollmentRequest(offersRequest);
		//Call the enrollmentServiceClient  using enrollementRequest and get enrollmentResponse
		EnrollmentResponse enrollmentResponse=enrollmentServiceClient.enrollment(enrollmentRequest);



        //prepare the request for dao object. convert offersRequest to daoRequest
		OffersDaoRequest daoReq = requestBuilder.buildDaoRequest(offersRequest);
		// call dao by sending offersDaoReq and get the daoresp
		OffersDaoResponse daoResp = offersDao.getOffers(daoReq);


		//10. apply business logic in dao response

		//11. prepare the offersResponse

		OffersResponse offersResp = responseBuilder.buildOffersResp(daoResp,cardVerifyResposne,enrollmentResponse);


		return offersResp;
	}



}
