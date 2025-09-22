package com.vilius.telia.soap.model;

import java.util.List;

public record ServiceDetails(String planType, String dataLimit, Boolean roamingEnabled, List<String> additionalServices) {
}
