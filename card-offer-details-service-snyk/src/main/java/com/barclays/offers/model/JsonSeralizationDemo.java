package com.barclays.offers.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.*;

public class JsonSeralizationDemo {

    public static void main(String[] args) throws JsonProcessingException {


        OffersResponse offersResponse=new OffersResponse();

        StatusBlock statusBlock=new StatusBlock();
        statusBlock.setRespCode("0");
        statusBlock.setRespMsg("Sucess");

        List<OffersDetails> offerList=new ArrayList<OffersDetails>();

        OffersDetails offers1=new OffersDetails();
        offers1.setDate("13-06-2025");
        offers1.setDesc("offers1");
        offers1.setName(null);
        offers1.setOfferId("12345678");
        offers1.setStatus("sucess");
        offers1.setImageUrl("http:rahulwagh.com");

        OffersDetails offers2 =new OffersDetails();
        offers2.setDate("13-06-2025");
        offers2.setDesc("offers2");
        offers2.setName(null);
        offers2.setOfferId("12345678");
        offers2.setStatus("sucess");
        offers2.setImageUrl("http:rahulwagh.com");

        OffersDetails offers3=new OffersDetails();
        offers3.setDate("13-06-2025");
        offers3.setDesc("offers3");
        offers3.setName(null);
        offers3.setOfferId("12345678");
        offers3.setStatus("sucess");
        offers3.setImageUrl("http:rahulwagh.com");

        OffersDetails offers4=new OffersDetails();
        offers4.setDate("13-06-2025");
        offers4.setDesc("offers1");
        offers4.setName(null);
        offers4.setOfferId("12345678");
        offers4.setStatus("sucess");
        offers4.setImageUrl("http:rahulwagh.com");

        offerList.add(offers1);
        offerList.add(offers2);
        offerList.add(offers3);
        offerList.add(offers4);


        offersResponse.setOffers(offerList);
        offersResponse.setStatusBlock(statusBlock);

        ObjectMapper objectMapper=new ObjectMapper();

        String jsonData=objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(offersResponse);

        System.out.println("jsonData" + jsonData);




    }
}
