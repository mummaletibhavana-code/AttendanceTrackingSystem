package com.codegnan.web.service;

import java.util.List;

import com.codegnan.web.model.Attend;
import com.codegnan.web.exception.AttendNotFoundException;

public interface AttendService {

    void addAttend(Attend attend);

    List<Attend> getAllAttends();

    Attend getAttendById(int id) throws AttendNotFoundException;

    void updateAttend(Attend attend) throws AttendNotFoundException;

    void deleteAttend(int id) throws AttendNotFoundException;
}
