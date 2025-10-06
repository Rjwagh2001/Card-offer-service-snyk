/**
 * All rights are reserved @2025 by Rahul Wagh
 */
package com.barclays.offers.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 
 */
@Data
@JsonInclude(value= JsonInclude.Include.NON_NULL)
public class OffersDetails {

	
	private String OfferId;
	private String name;
	private String imageUrl;
	private String desc;
	private String date;
	private String status;
}
