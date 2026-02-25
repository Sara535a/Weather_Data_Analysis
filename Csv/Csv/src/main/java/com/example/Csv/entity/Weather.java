package com.example.Csv.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
@Entity
@Table(name = "weatherdata")

public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public Double getTemperature() {
		return temperature;
	}
	public void setTemperature(Double temperature) {
		this.temperature = temperature;
	}
	public Double getHumidity() {
		return humidity;
	}
	public void setHumidity(Double humidity) {
		this.humidity = humidity;
	}
	public Double getPressure() {
		return pressure;
	}
	public void setPressure(Double pressure) {
		this.pressure = pressure;
	}
	public Double getHeatIndex() {
		return heatIndex;
	}
	public void setHeatIndex(Double heatIndex) {
		this.heatIndex = heatIndex;
	}
	@Column(name="WeatherDate")
	private LocalDate date;
	@Column(name="WeatherCondition")
    private String condition;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    @Column(name="WeatherHeatIndex")
    private Double heatIndex;
}