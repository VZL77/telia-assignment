package com.vilius.telia.soap.model;

public record MobileService(String serviceId,
                            String serviceType,
                            String customerId,
                            String subscriptionId,
                            ServiceDetails serviceDetails,
                            CustomerDetails customerDetails) {
}
