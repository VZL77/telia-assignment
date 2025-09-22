package com.vilius.telia.soap.mapper;

import com.vilius.telia.soap.*;
import com.vilius.telia.soap.model.CustomerDetails;
import com.vilius.telia.soap.model.MobileService;
import com.vilius.telia.soap.model.ServiceDetails;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MobileServiceProviderMapper {

    public MobileService toMobileService(PostServiceRequest request) {
        return new MobileService(
                request.getServiceId(),
                request.getServiceType(),
                request.getCustomerId(),
                request.getSubscriptionId(),
                toServiceDetails(request.getServiceDetailsRequest()),
                toCustomerDetails(request.getCustomerDetailsRequest())
        );
    }

    public MobileService toMobileService(UpdateServiceRequest request, MobileService existingService) {
        var serviceDetails = request.getServiceDetailsRequest() != null
                ? updateServiceDetails(request.getServiceDetailsRequest(), existingService.serviceDetails())
                : existingService.serviceDetails();
        var customerDetails = request.getCustomerDetailsRequest() != null
                ? updateCustomerDetails(request.getCustomerDetailsRequest(), existingService.customerDetails())
                : existingService.customerDetails();

        return new MobileService(
                request.getServiceId(),
                existingService.serviceType(),
                request.getCustomerId() != null ? request.getCustomerId() : existingService.customerId(),
                existingService.subscriptionId(),
                serviceDetails,
                customerDetails
        );
    }

    public ServiceDataResponse toServiceDataResponse(MobileService mobileService) {
        var response = new ServiceDataResponse();
        response.setServiceId(mobileService.serviceType());
        response.setServiceType(mobileService.serviceType());
        response.setCustomerId(mobileService.customerId());
        response.setSubscriptionId(mobileService.subscriptionId());
        response.setServiceDetailsResponse(toServiceDetailsResponse(mobileService.serviceDetails()));
        response.setCustomerDetailsResponse(toCustomerDetailsResponse(mobileService.customerDetails()));
        return response;
    }

    private ServiceDetails toServiceDetails(ServiceDetailsRequest request) {
        var additionalServices = request.getAdditionalServices() != null
                ? request.getAdditionalServices().getService()
                : null;
        return new ServiceDetails(
                request.getPlanType(),
                request.getDataLimit(),
                request.isRoamingEnabled(),
                additionalServices
        );
    }

    private ServiceDetails updateServiceDetails(ServiceDetailsRequest request, ServiceDetails existingDetails) {
        var additionalService = request.getAdditionalServices() != null
                ? request.getAdditionalServices().getService()
                : existingDetails.additionalServices();
        return new ServiceDetails(
                request.getPlanType() != null ? request.getPlanType() : existingDetails.planType(),
                request.getDataLimit() != null ? request.getDataLimit() : existingDetails.dataLimit(),
                request.isRoamingEnabled(),
                additionalService
        );
    }

    private CustomerDetails toCustomerDetails(CustomerDetailsRequest request) {
        return new CustomerDetails(
                request.getName(),
                request.getAddress() != null ? toAddress(request.getAddress()) : null,
                request.getContactNumber()
        );
    }

    private CustomerDetails updateCustomerDetails(CustomerDetailsRequest request, CustomerDetails existingDetails) {
        return new CustomerDetails(
                existingDetails.name(),
                request.getAddress() != null ? toAddress(request.getAddress()) : existingDetails.address(),
                request.getContactNumber() != null ? request.getContactNumber() : existingDetails.contactNumber()
        );
    }

    private ServiceDetailsResponse toServiceDetailsResponse(ServiceDetails serviceDetails) {
        var response = new ServiceDetailsResponse();
        response.setPlanType(serviceDetails.planType());
        response.setDataLimit(serviceDetails.dataLimit());
        response.setRoamingEnabled(serviceDetails.roamingEnabled());

        if (serviceDetails.additionalServices() != null) {
            response.setAdditionalServices(toAdditionalServices(serviceDetails.additionalServices()));
        }
        return response;
    }

    private AdditionalServices toAdditionalServices(List<String> additionalServices) {
        var response = new AdditionalServices();
        response.getService().addAll(additionalServices);
        return response;
    }

    private CustomerDetailsResponse toCustomerDetailsResponse(CustomerDetails customerDetails) {
        var response = new CustomerDetailsResponse();
        response.setName(customerDetails.name());
        response.setContactNumber(customerDetails.contactNumber());
        if (customerDetails.address() != null) {
            response.setAddress(toAddressResponse(customerDetails.address()));
        }
        return response;
    }

    private com.vilius.telia.soap.model.Address toAddress(Address addressRequest) {
        return new com.vilius.telia.soap.model.Address(
                addressRequest.getStreet(),
                addressRequest.getCity(),
                addressRequest.getPostalCode(),
                addressRequest.getPostalCode());
    }

    private Address toAddressResponse(com.vilius.telia.soap.model.Address address) {
        var response = new Address();
        response.setStreet(address.street());
        response.setCity(address.city());
        response.setPostalCode(address.postalCode());
        response.setCountry(address.country());
        return response;
    }

}
