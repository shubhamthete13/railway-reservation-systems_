package com.example.railway.service;

import java.time.LocalDate;
import java.util.List;

import com.example.railway.entity.Timetable;

public interface TimetableService {
	List<Timetable> getAllTimetables();
    Timetable getTimetableById(Long timetableId);
    Timetable saveTimetable(Timetable timetable);
    void deleteTimetable(Long timetableId);
	Timetable updateTimetable(Long timetableId, Timetable timetable);
	Timetable getTimetableByTrainId(long trainId);
	}
