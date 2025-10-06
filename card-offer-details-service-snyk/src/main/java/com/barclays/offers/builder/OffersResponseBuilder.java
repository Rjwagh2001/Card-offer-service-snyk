package com.barclays.offers.builder;

import com.barclays.offers.model.*;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class OffersResponseBuilder {

    public OffersResponse buildOffersResp(OffersDaoResponse daoResp, CardVerifyResposne cardVerifyResposne, EnrollmentResponse enrollmentResponse) {

        //service response
        OffersResponse offersResponse=new OffersResponse();

        List<OffersDetails> offerList=new ArrayList<OffersDetails>();

        //get the list from Dao and prepare the service response
        for( OffersDaoDetails offersDaoList :daoResp.getOffersDaoList()){

            OffersDetails offersDetails=new OffersDetails();

            offersDetails.setName(offersDaoList.getName());
            offersDetails.setStatus(offersDaoList.getStatus());
            offersDetails.setDesc(offersDaoList.getDesc());
            offersDetails.setImageUrl(offersDaoList.getImageUrl());
            offersDetails.setDate(offersDaoList.getDate());
            offersDetails.setOfferId(offersDetails.getOfferId());


            offerList.add(offersDetails);


        }

        offersResponse.setOffers(offerList);

        StatusBlock statusBlock=new StatusBlock();
        statusBlock.setRespMsg(daoResp.getRespMsg());
        statusBlock.setRespCode(daoResp.getRespCode());
        offersResponse.setStatusBlock(statusBlock);

        return offersResponse;
    }
}
