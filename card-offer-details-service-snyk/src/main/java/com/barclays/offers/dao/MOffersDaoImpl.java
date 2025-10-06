package com.barclays.offers.dao;

import com.barclays.offers.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.verify.svcclient.ICardVerifyServiceClient;

import java.util.ArrayList;
import java.util.List;

@Component

public class MOffersDaoImpl implements IOffersDao {


	public OffersDaoResponse getOffers(OffersDaoRequest offersDaoRequest) {

		OffersDaoResponse offersDaoResponse = new OffersDaoResponse();


		String dbRespCode="0";
		String dbRespMsg="sucess";

		List<OffersDaoDetails> offersDaoList=new ArrayList<OffersDaoDetails>();

		OffersDaoDetails offersDetailsDaoList1=new OffersDaoDetails();

		offersDetailsDaoList1.setDate("13-06-2025");
		offersDetailsDaoList1.setDesc("offers1");
		offersDetailsDaoList1.setName(null);
		offersDetailsDaoList1.setOfferId("12345678");
		offersDetailsDaoList1.setStatus("sucess");
		offersDetailsDaoList1.setImageUrl("http:rahulwagh.com");

		OffersDaoDetails offersDetailsDaoList2=new OffersDaoDetails();

		offersDetailsDaoList2.setDate("13-06-2025");
		offersDetailsDaoList2.setDesc("offers1");
		offersDetailsDaoList2.setName(null);
		offersDetailsDaoList2.setOfferId("12345678");
		offersDetailsDaoList2.setStatus("sucess");
		offersDetailsDaoList2.setImageUrl("http:rahulwagh.com");

		offersDaoList.add(offersDetailsDaoList1);
		offersDaoList.add(offersDetailsDaoList2);


		offersDaoResponse.setOffersDaoList(offersDaoList);
		offersDaoResponse.setRespCode(dbRespCode);
		offersDaoResponse.setRespMsg(dbRespMsg);

		return offersDaoResponse;
	}



}
