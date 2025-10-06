package com.barclays.offers.model;

import lombok.Data;

@Data
public class OffersDaoRequest {

    private String cardNumber;
    private String clientId;
    private String channelId;
    private String typeOfErrors;

}
