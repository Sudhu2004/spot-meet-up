package com.meetupoptimizer.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meetupoptimizer.provider.places.PlaceProvider;
import com.meetupoptimizer.provider.places.StaticJsonPlaceProvider;
import com.meetupoptimizer.provider.travel.DummyTravelProvider;
import com.meetupoptimizer.provider.travel.TravelProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ProviderConfig {

    @Bean
    @Primary
    public PlaceProvider placeProvider(ObjectMapper objectMapper) {
        return new StaticJsonPlaceProvider(objectMapper);
    }

    @Bean
    @Primary
    public TravelProvider travelProvider() {
        return new DummyTravelProvider();
    }
}
