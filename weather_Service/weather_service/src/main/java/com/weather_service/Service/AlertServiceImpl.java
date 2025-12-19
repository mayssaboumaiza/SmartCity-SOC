package com.weather_service.Service;

import net.devh.boot.grpc.server.service.GrpcService;
import com.weather_service.proto.*;
import com.weather_service.Repositories_JPA.AlertRepository;
import com.weather_service.Entites_JPA.AlertData;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class AlertServiceImpl extends AlertServiceGrpc.AlertServiceImplBase {

    @Autowired
    private AlertRepository alertRepository;

    @Override
    public void getAlerts(AlertRequest request, StreamObserver<AlertResponse> responseObserver) {
        String zone = request.getZone();

        AlertData data = alertRepository.findByZone(zone)
                .orElseGet(() -> {
                    AlertData defaultData = new AlertData();
                    defaultData.setZone(zone);
                    defaultData.setStorm(false);
                    defaultData.setFlood(false);
                    defaultData.setEarthquake(false);
                    defaultData.setFire(false);
                    defaultData.setAlertMessage("No alerts");
                    alertRepository.save(defaultData);
                    return defaultData;
                });

        AlertResponse response = AlertResponse.newBuilder()
                .setStorm(data.isStorm())
                .setFlood(data.isFlood())
                .setEarthquake(data.isEarthquake())
                .setFire(data.isFire())
                .setAlertMessage(data.getAlertMessage())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
