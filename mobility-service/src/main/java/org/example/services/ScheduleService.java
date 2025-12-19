package org.example.services;


import org.example.entities.Line;
import org.example.entities.Stop;
import org.springframework.stereotype.Service;
import org.example.entities.Schedule;
import org.example.repositories.ScheduleRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public Optional<Schedule> getScheduleById(Long id) {
        return scheduleRepository.findById(id);
    }

    public Schedule createSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public void initSchedules(LineService lineService, StopService stopService) {
        if(getAllSchedules().isEmpty()) {
            List<Line> lines = lineService.getAllLines();
            List<Stop> stops = stopService.getAllStops();

            if(!lines.isEmpty() && !stops.isEmpty()) {
                createSchedule(new Schedule(null, lines.get(0), stops.get(0), LocalTime.of(8, 0), LocalDate.now()));
                createSchedule(new Schedule(null, lines.get(1), stops.get(1), LocalTime.of(9, 0), LocalDate.now()));
            }
        }
    }

    public Schedule updateSchedule(Long id, Schedule scheduleDetails) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found"));
        schedule.setLine(scheduleDetails.getLine());
        schedule.setStop(scheduleDetails.getStop());
        schedule.setArrivalTime(scheduleDetails.getArrivalTime());
        schedule.setDate(scheduleDetails.getDate());
        return scheduleRepository.save(schedule);
    }

    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }
}

