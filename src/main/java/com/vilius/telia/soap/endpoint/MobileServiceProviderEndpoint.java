package com.vilius.telia.soap.endpoint;

import com.vilius.telia.soap.*;
import com.vilius.telia.soap.service.MobileServiceProviderService;
import jakarta.xml.bind.JAXBElement;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import javax.xml.namespace.QName;

@Endpoint
public class MobileServiceProviderEndpoint {

    private static final String NAMESPACE_URI = "http://telia.vilius.com/soap";

    private final MobileServiceProviderService mobileService;

    public MobileServiceProviderEndpoint(MobileServiceProviderService mobileService) {
        this.mobileService = mobileService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "PostServiceRequest")
    @ResponsePayload
    public JAXBElement<PostServiceResponse> createMobileService(@RequestPayload JAXBElement<PostServiceRequest> request) {
        return toJaxbElement(mobileService.createMobileService(request.getValue()), PostServiceResponse.class);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetServiceRequest")
    @ResponsePayload
    public JAXBElement<GetServiceResponse> getMobileService(@RequestPayload JAXBElement<GetServiceRequest> request) {
        return toJaxbElement(mobileService.getMobileService(request.getValue().getServiceId()), GetServiceResponse.class);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "UpdateServiceRequest")
    @ResponsePayload
    public JAXBElement<PostServiceResponse> updateMobileService(@RequestPayload JAXBElement<UpdateServiceRequest> request) {
        return toJaxbElement(mobileService.updateMobileService(request.getValue()), PostServiceResponse.class);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServiceRequest")
    @ResponsePayload
    public JAXBElement<PostServiceResponse> deleteMobileService(@RequestPayload JAXBElement<DeleteServiceRequest> request) {
        return toJaxbElement(mobileService.deleteMobileService(request.getValue().getServiceId()), PostServiceResponse.class);
    }

    private <T> JAXBElement<T> toJaxbElement(T obj, Class<T> cl) {
        return new JAXBElement<>(new QName(cl.getSimpleName()), cl, obj);
    }




}
