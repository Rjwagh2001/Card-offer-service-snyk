package com.barclays.offers.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class OffersDaoResponse {

   private String respCode;
   private String respMsg;

   List<OffersDaoDetails> offersDaoList=new ArrayList<OffersDaoDetails>();

}
