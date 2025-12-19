package com.weather_service.Service;

import net.devh.boot.grpc.server.service.GrpcService;
import com.weather_service.proto.*;
import com.weather_service.Repositories_JPA.AirQualityRepository;
import com.weather_service.Entites_JPA.AirQualityData;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class AirQualityServiceImpl extends AirQualityServiceGrpc.AirQualityServiceImplBase {

    @Autowired
    private AirQualityRepository airQualityRepository;

    @Override
    public void getAirQuality(AirQualityRequest request, StreamObserver<AirQualityResponse> responseObserver) {
        String zone = request.getZone();

        AirQualityData data = airQualityRepository.findByZone(zone)
                .orElseGet(() -> {
                    AirQualityData defaultData = new AirQualityData();
                    defaultData.setZone(zone);
                    defaultData.setAqi(42);
                    defaultData.setNo2(15.0);
                    defaultData.setCo2(400.0);
                    defaultData.setO3(30.0);
                    defaultData.setStatus("Good");
                    airQualityRepository.save(defaultData);
                    return defaultData;
                });

        AirQualityResponse response = AirQualityResponse.newBuilder()
                .setAqi(data.getAqi())
                .setNo2(data.getNo2())
                .setCo2(data.getCo2())
                .setO3(data.getO3())
                .setStatus(data.getStatus())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
