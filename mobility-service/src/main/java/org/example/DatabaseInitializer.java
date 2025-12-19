package org.example;


import org.example.entities.Line;
import org.example.entities.Stop;
import org.example.entities.Schedule;
import org.example.entities.ServiceStatus;
import org.example.services.LineService;
import org.example.services.StopService;
import org.example.services.ScheduleService;
import org.example.services.ServiceStatusService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

@Configuration
public class DatabaseInitializer {

    @Bean
    CommandLineRunner initDatabase(LineService lineService,
                                   StopService stopService,
                                   ScheduleService scheduleService,
                                   ServiceStatusService serviceStatusService) {
        return args -> {
            // ---- Lignes ----
            if(lineService.getAllLines().isEmpty()) {
                lineService.createLine(new Line(null, "Ligne A", "Description Ligne A", "ACTIVE"));
                lineService.createLine(new Line(null, "Ligne B", "Description Ligne B", "ACTIVE"));
                lineService.createLine(new Line(null, "Ligne C", "Description Ligne C", "ACTIVE"));
                lineService.createLine(new Line(null, "Ligne D", "Description Ligne D", "ACTIVE"));
                lineService.createLine(new Line(null, "Ligne E", "Description Ligne E", "ACTIVE"));
            }

            // ---- Arrêts ----
            if(stopService.getAllStops().isEmpty()) {
                stopService.createStop(new Stop(null, "Stop 1", 36.8000, 10.1800));
                stopService.createStop(new Stop(null, "Stop 2", 36.8050, 10.1850));
                stopService.createStop(new Stop(null, "Stop 3", 36.8100, 10.1900));
                stopService.createStop(new Stop(null, "Stop 4", 36.8150, 10.1950));
                stopService.createStop(new Stop(null, "Stop 5", 36.8200, 10.2000));
            }

            // ---- Horaires ----
            if(scheduleService.getAllSchedules().isEmpty()) {
                var lines = lineService.getAllLines();
                var stops = stopService.getAllStops();

                scheduleService.createSchedule(new Schedule(null, lines.get(0), stops.get(0), LocalTime.of(8, 0), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(0), stops.get(1), LocalTime.of(8, 15), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(1), stops.get(2), LocalTime.of(9, 0), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(1), stops.get(3), LocalTime.of(9, 20), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(2), stops.get(4), LocalTime.of(10, 0), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(3), stops.get(0), LocalTime.of(11, 0), LocalDate.now()));
                scheduleService.createSchedule(new Schedule(null, lines.get(4), stops.get(1), LocalTime.of(12, 0), LocalDate.now()));
            }

            // ---- Statuts des services ----
            if(serviceStatusService.getAllStatuses().isEmpty()) {
                var lines = lineService.getAllLines();
                serviceStatusService.createStatus(new ServiceStatus(null, lines.get(0), "ON_TIME", "Service en temps", Instant.now()));
                serviceStatusService.createStatus(new ServiceStatus(null, lines.get(1), "DELAYED", "Retard de 10 min", Instant.now()));
                serviceStatusService.createStatus(new ServiceStatus(null, lines.get(2), "CANCELLED", "Service annulé aujourd'hui", Instant.now()));
            }

            System.out.println("Base de données initialisée avec plusieurs lignes, stops et horaires !");
        };
    }
}

