package com.barclays.offers.model;

import lombok.Data;

 @Data
public class OffersRequest {

	 private String cardNum;
	 private String clientId;
	 private String channelId;
	 private String msgTs;
	 private String corelationId;
	 private String authToken;


	 @Override
	 public String toString() {
		 return "OffersRequest{" +
				 "cardNum='" + cardNum + '\'' +
				 ", clientId='" + clientId + '\'' +
				 ", channelId='" + channelId + '\'' +
				 ", msgTs='" + msgTs + '\'' +
				 ", corelationId='" + corelationId + '\'' +
				 ", authToken='" + authToken + '\'' +
				 '}';
	 }

	 public OffersRequest(String cardNum, String clientId, String channelId, String msgTs, String corelationId, String authToken) {
		 this.cardNum = cardNum;
		 this.clientId = clientId;
		 this.channelId = channelId;
		 this.msgTs = msgTs;
		 this.corelationId = corelationId;
		 this.authToken = authToken;
	 }


	 public OffersRequest(){

	 }
	 public String getCardNum() {
		 return cardNum;
	 }

	 public void setCardNum(String cardNum) {
		 this.cardNum = cardNum;
	 }

	 public String getClientId() {
		 return clientId;
	 }

	 public void setClientId(String clientId) {
		 this.clientId = clientId;
	 }

	 public String getChannelId() {
		 return channelId;
	 }

	 public void setChannelId(String channelId) {
		 this.channelId = channelId;
	 }

	 public String getMsgTs() {
		 return msgTs;
	 }

	 public void setMsgTs(String msgTs) {
		 this.msgTs = msgTs;
	 }

	 public String getCorelationId() {
		 return corelationId;
	 }

	 public void setCorelationId(String corelationId) {
		 this.corelationId = corelationId;
	 }

	 public String getAuthToken() {
		 return authToken;
	 }

	 public void setAuthToken(String authToken) {
		 this.authToken = authToken;
	 }



}
