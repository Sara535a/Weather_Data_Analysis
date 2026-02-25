package com.example.Csv.controller;

import com.example.Csv.entity.Weather;
import com.example.Csv.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        return service.uploadCsv(file);
    }

    @GetMapping("/All")
    public List<Weather> all() {
        return service.getAll();
    }

    @GetMapping("/by-date")
    public List<Weather> byDate(@RequestParam String date) {
        return service.getByDate(LocalDate.parse(date));
    }

    @GetMapping("/by-month")
    public List<Weather> byMonth(@RequestParam int month, @RequestParam int year) {
        return service.getByMonthYear(month, year);
    }

    @GetMapping("/monthly-stats")
    public double[] stats(@RequestParam int month, @RequestParam int year) {
        return service.getMonthlyTempStats(month, year);
    }
}