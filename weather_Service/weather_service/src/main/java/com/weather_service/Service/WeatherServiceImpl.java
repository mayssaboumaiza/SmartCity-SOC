package com.weather_service.Service;

import net.devh.boot.grpc.server.service.GrpcService;
import com.weather_service.proto.*;
import com.weather_service.Repositories_JPA.WeatherRepository;
import com.weather_service.Entites_JPA.WeatherData;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class WeatherServiceImpl extends WeatherServiceGrpc.WeatherServiceImplBase {

    @Autowired
    private WeatherRepository weatherRepository;

    @Override
    public void getRealTimeWeather(WeatherRequest request, StreamObserver<WeatherResponse> responseObserver) {
        String zone = request.getZone();

        WeatherData weatherData = weatherRepository.findByZone(zone)
                .orElseGet(() -> {
                    WeatherData defaultData = new WeatherData();
                    defaultData.setZone(zone);
                    defaultData.setTemperature(25.0);
                    defaultData.setHumidity(50.0);
                    defaultData.setWindSpeed(10.0);
                    defaultData.setRaining(false);
                    defaultData.setSummary("Clear Sky");
                    weatherRepository.save(defaultData);
                    return defaultData;
                });

        WeatherResponse response = WeatherResponse.newBuilder()
                .setTemperature(weatherData.getTemperature())
                .setHumidity(weatherData.getHumidity())
                .setWindSpeed(weatherData.getWindSpeed())
                .setIsRaining(weatherData.isRaining())
                .setSummary(weatherData.getSummary())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
