package com.example.railway.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Station {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stationId;

    @Column(nullable = false)
    private String stationCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @OneToMany(mappedBy = "sourceStation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Timetable> sourceTimetables;  // A station can be the source of many timetables

    @OneToMany(mappedBy = "destinationStation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Timetable> destinationTimetables;  // A station can be the destination of many timetables

    // Getters and Setters
    public Long getStationId() {
        return stationId;
    }

    public void setStationId(Long stationId) {
        this.stationId = stationId;
    }

    public String getStationCode() {
        return stationCode;
    }

    public void setStationCode(String stationCode) {
        this.stationCode = stationCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @JsonManagedReference
    public List<Timetable> getSourceTimetables() {
        return sourceTimetables;
    }

    public void setSourceTimetables(List<Timetable> sourceTimetables) {
        this.sourceTimetables = sourceTimetables;
    }

    @JsonManagedReference
    public List<Timetable> getDestinationTimetables() {
        return destinationTimetables;
    }

    public void setDestinationTimetables(List<Timetable> destinationTimetables) {
        this.destinationTimetables = destinationTimetables;
    }

	@Override
	public String toString() {
		return "Station [name=" + name + "]";
	}
	
	
	

}
