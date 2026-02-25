package com.example.Csv.service;

import com.example.Csv.entity.Weather;
import com.example.Csv.repository.WeatherRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class WeatherService {

    private final WeatherRepository repo;

    public WeatherService(WeatherRepository repo) {
        this.repo = repo;
    }

    public String uploadCsv(MultipartFile file) {
        try (BufferedReader reader =new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            List<Weather> list = new ArrayList<>();
            String line;
            boolean isHeader = true;
            while ((line = reader.readLine()) != null) {
                if (isHeader) { 
                    isHeader = false;
                    continue;
                }
                String parts[] = line.split(",");
                Weather w = new Weather();
                w.setDate(LocalDate.parse(parts[0]));   
                w.setCondition(parts[1]);               
                w.setTemperature(Double.parseDouble(parts[2]));
                w.setHumidity(Double.parseDouble(parts[3]));
                w.setPressure(Double.parseDouble(parts[4]));
                w.setHeatIndex(Double.parseDouble(parts[5]));

                list.add(w);
            }
            repo.saveAll(list);
            return "Saved "+ list.size() +" records";
        } catch (Exception e) {
            throw new RuntimeException("failed", e);
        }
    }

    public List<Weather> getAll() {
        return repo.findAll();
    }
    public List<Weather> getByDate(LocalDate date) {
        List<Weather> result = new ArrayList<>();
        for (Weather w : repo.findAll()) {
            if (w.getDate().equals(date)) {
                result.add(w);
            }
        }
        return result;
    }

    public List<Weather> getByMonthYear(int month, int year) {
        List<Weather> result = new ArrayList<>();
        for (Weather w : repo.findAll()) {
            if (w.getDate().getMonthValue() == month && w.getDate().getYear() == year){
                result.add(w);
            }
        }
        return result;
    }

    public double[] getMonthlyTempStats(int month, int year) {
        List<Double> temps = new ArrayList<>();

        for (Weather w : getByMonthYear(month, year)) {
            temps.add(w.getTemperature());
        }
        Collections.sort(temps);
        double min = temps.get(0);
        double max = temps.get(temps.size() - 1);
        double median;
        int n =temps.size();
        if (n % 2 ==0) {
            median = (temps.get(n/2-1)+temps.get(n/2))/2;
        } else {
            median =temps.get(n/2);
        }

        return new double[]{min,median,max};
    }
}