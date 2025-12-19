package com.weather_service.Service;

import net.devh.boot.grpc.server.service.GrpcService;
import com.weather_service.proto.*;
import com.weather_service.Repositories_JPA.CompareRepository;
import com.weather_service.Entites_JPA.CompareData;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class CompareServiceImpl extends CompareServiceGrpc.CompareServiceImplBase {

    @Autowired
    private CompareRepository compareRepository;

    @Override
    public void compareZones(CompareRequest request, StreamObserver<CompareResponse> responseObserver) {
        String zone1 = request.getZone1();
        String zone2 = request.getZone2();

        CompareData data = compareRepository.findByZone1AndZone2(zone1, zone2)
                .orElseGet(() -> {
                    CompareData defaultData = new CompareData();
                    defaultData.setZone1(zone1);
                    defaultData.setZone2(zone2);
                    defaultData.setComparison("No data yet for " + zone1 + " and " + zone2);
                    compareRepository.save(defaultData);
                    return defaultData;
                });

        CompareResponse response = CompareResponse.newBuilder()
                .setComparison(data.getComparison())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
