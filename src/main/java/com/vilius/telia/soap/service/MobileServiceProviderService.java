package com.vilius.telia.soap.service;

import com.vilius.telia.soap.GetServiceResponse;
import com.vilius.telia.soap.PostServiceRequest;
import com.vilius.telia.soap.PostServiceResponse;
import com.vilius.telia.soap.UpdateServiceRequest;
import com.vilius.telia.soap.mapper.MobileServiceProviderMapper;
import com.vilius.telia.soap.model.MobileService;
import com.vilius.telia.soap.repository.MobileServiceProviderRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MobileServiceProviderService {

    private final MobileServiceProviderMapper mapper;

    private final MobileServiceProviderRepository repository;

    private final TransformationService transformationService;

    public MobileServiceProviderService(
            MobileServiceProviderMapper mapper,
            MobileServiceProviderRepository repository,
            TransformationService transformationService
    ) {
        this.mapper = mapper;
        this.repository = repository;
        this.transformationService = transformationService;
    }

    public PostServiceResponse createMobileService(PostServiceRequest request) {
        var errorMessage = validateMandatoryFields(request);
        if (errorMessage != null) {
           return toErrorResponse("400", errorMessage);
        }

        if (getById(request.getServiceId()).isPresent()) {
            return toErrorResponse("409", "Service already exists");
        }

        var mobileService = mapper.toMobileService(request);
        repository.createMobileService(mobileService);
        return toSuccessResponse("Service successfully added");
    }

    public GetServiceResponse getMobileService(String serviceId) {
        var response = new GetServiceResponse();
        return getById(serviceId)
                .map(mapper::toServiceDataResponse)
                .map(transformationService::applyTransformations)
                .map(s -> {
                    response.setStatus("Success");
                    response.setMessage("Service successfully retrieved");
                    response.setServiceData(s);
                    return response;
                })
                .orElseGet(() -> {
                    response.setStatus("Error");
                    response.setErrorCode("404");
                    response.setErrorMessage("Service not found");
                    return response;
                });
    }

    public PostServiceResponse updateMobileService(UpdateServiceRequest request) {
        var serviceId = request.getServiceId();
        if (emptyOrNullString(serviceId)) {
            return  toErrorResponse("400", "ServiceId is mandatory");
        }

        return getById(serviceId)
                .map(s -> mapper.toMobileService(request, s))
                .map(repository::updateMobileService)
                .map(s -> toSuccessResponse("Service successfully updated"))
                .orElseGet(() -> toErrorResponse("404", "Service not found"));
    }

    public PostServiceResponse deleteMobileService(String serviceId) {
       return getById(serviceId)
                .map(s -> repository.deleteMobileService(s.serviceId()))
                .map(s -> toSuccessResponse("Service successfully deleted"))
                .orElseGet(() -> toErrorResponse("404", "Service not found"));
    }

    private Optional<MobileService> getById(String serviceId) {
        return repository.getMobileServiceById(serviceId);
    }

    private String validateMandatoryFields(PostServiceRequest request) {
        if (emptyOrNullString(request.getServiceId())) {
            return  "ServiceId is mandatory";
        }
        if (emptyOrNullString(request.getServiceType())) {
            return "ServiceType is mandatory";
        }
        if (emptyOrNullString(request.getCustomerId())) {
            return "CustomerId is mandatory";
        }
        if (emptyOrNullString(request.getSubscriptionId())) {
            return "SubscriptionId is mandatory";
        }

        var serviceDetails = request.getServiceDetailsRequest();
        if (serviceDetails == null) {
            return "ServiceDetails is mandatory";
        }
        if (emptyOrNullString(serviceDetails.getPlanType())) {
            return "PlanType is mandatory";
        }

        var customerDetails = request.getCustomerDetailsRequest();
        if (customerDetails == null) {
            return "CustomerDetails is mandatory";
        }
        if (emptyOrNullString(customerDetails.getName())) {
            return "Name is mandatory";
        }
        if (emptyOrNullString(customerDetails.getContactNumber())) {
            return "ContactNumber is mandatory";
        }
        return null;
    }

    private static boolean emptyOrNullString(String field) {
        return field == null || field.trim().isEmpty();
    }

    private PostServiceResponse toErrorResponse(String code, String message) {
        var response = new PostServiceResponse();
        response.setStatus("Error");
        response.setErrorCode(code);
        response.setErrorMessage(message);
        return response;
    }

    private PostServiceResponse toSuccessResponse(String message) {
        var response = new PostServiceResponse();
        response.setStatus("Success");
        response.setMessage(message);
        return response;
    }
}
