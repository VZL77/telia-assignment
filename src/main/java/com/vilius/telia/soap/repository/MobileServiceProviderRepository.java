package com.vilius.telia.soap.repository;

import com.vilius.telia.soap.model.MobileService;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class MobileServiceProviderRepository {

    private final Map<String, MobileService> mobileServiceDb = new ConcurrentHashMap<>();

    public String createMobileService(MobileService mobileService) {
        mobileServiceDb.put(mobileService.serviceId(), mobileService);
        return mobileService.serviceId();
    }

    public Optional<MobileService> getMobileServiceById(String serviceId) {
        return Optional.ofNullable(mobileServiceDb.get(serviceId));
    }

    public String updateMobileService(MobileService mobileService) {
        mobileServiceDb.put(mobileService.serviceId(), mobileService);
        return mobileService.serviceId();
    }

    public String deleteMobileService(String serviceId) {
        mobileServiceDb.remove(serviceId);
        return serviceId;
    }




}
