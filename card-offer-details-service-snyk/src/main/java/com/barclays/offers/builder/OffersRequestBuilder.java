package com.barclays.offers.builder;

import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersRequest;
import org.springframework.stereotype.Component;

@Component
public class OffersRequestBuilder {

    public CardVerifyRequest buildCardVerifyRequest(OffersRequest offersRequest) {
        CardVerifyRequest cardVerifyRequest=new CardVerifyRequest();
        return cardVerifyRequest;
    }


    /*
    * Desc: Preparing the request using offersRequest
    *
    * */
    public EnrollmentRequest buildEnrollmentRequest(OffersRequest offersRequest) {
        EnrollmentRequest enrollmentRequest=new EnrollmentRequest();
        enrollmentRequest.setCardNumber(offersRequest.getCardNum());
        enrollmentRequest.setClientId(offersRequest.getClientId());
        enrollmentRequest.setCorrelationId(offersRequest.getCorelationId());
        enrollmentRequest.setMessageTimeStamp(offersRequest.getMsgTs());
        return enrollmentRequest;
    }


    /*
    * Desc: Preapre the Dao request using offersRequest
    * param:OffersRequest
    * return:offersDaoRequest
    * */
    public OffersDaoRequest buildDaoRequest(OffersRequest offersRequest) {
        OffersDaoRequest offersDaoRequest=new OffersDaoRequest();
        offersDaoRequest.setCardNumber(offersRequest.getCardNum());
        offersDaoRequest.setClientId(offersRequest.getClientId());
        offersDaoRequest.setChannelId(offersRequest.getChannelId());
        //offersDaoRequest.setTypeOfErrors(offersRequest.gettypeOfErrors());
        return offersDaoRequest;
    }
}
