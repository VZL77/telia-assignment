package com.vilius.telia.soap.service;

import com.vilius.telia.soap.ServiceDataResponse;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class TransformationService {

    private static final Pattern CONTACT_NUMBER_PATTERN = Pattern.compile("^\\+\\d{11,15}$");

    public ServiceDataResponse applyTransformations(ServiceDataResponse response) {
        var customerDetails = response.getCustomerDetailsResponse();
        var serviceDetails = response.getServiceDetailsResponse();

        if ("123456789".equals(response.getCustomerId())) {
            customerDetails.setVIPCustomer(true);
        }

        if ("5G".equals(serviceDetails.getPlanType()) && serviceDetails.getDataLimit() == null) {
            serviceDetails.setSpecialOffer("ExtraData");
        }

        if (customerDetails.getAddress() == null || !"Sweden".equals(customerDetails.getAddress().getCountry())) {
            serviceDetails.setRoamingEnabled(null);
        }

        if (!CONTACT_NUMBER_PATTERN.matcher(customerDetails.getContactNumber()).matches()) {
            customerDetails.setError("InvalidContactNumber");
        }
        return response;
    }

}
