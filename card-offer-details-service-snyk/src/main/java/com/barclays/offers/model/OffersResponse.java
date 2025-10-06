package com.barclays.offers.model;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"statusBlock","offers"})
@JsonInclude(value = JsonInclude.Include.NON_NULL)

public class OffersResponse {

	private List<OffersDetails> offers;
	private StatusBlock statusBlock;
	
}
