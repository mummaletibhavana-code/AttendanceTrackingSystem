package com.codegnan.web.service;

import java.util.List;

import com.codegnan.web.dao.AttendDao;
import com.codegnan.web.dao.AttendDaoImpl;
import com.codegnan.web.exception.AttendNotFoundException;
import com.codegnan.web.model.Attend;

public class AttendServiceImpl implements AttendService {

    // DAO object
    private final AttendDao dao = new AttendDaoImpl();

    @Override
    public void addAttend(Attend attend) {
        dao.save(attend);
    }

    @Override
    public List<Attend> getAllAttends() {
        return dao.findAll();
    }

    @Override
    public Attend getAttendById(int id) throws AttendNotFoundException {

        Attend attend = dao.findById(id);

        if (attend == null) {
            throw new AttendNotFoundException("Record not found with ID: " + id);
        }

        return attend;
    }

    @Override
    public void updateAttend(Attend attend) throws AttendNotFoundException {

        Attend existing = dao.findById(attend.getId());

        if (existing == null) {
            throw new AttendNotFoundException(
                "Record not found with ID: " + attend.getId()
            );
        }

        dao.update(attend);
    }

    @Override
    public void deleteAttend(int id) throws AttendNotFoundException {

        Attend existing = dao.findById(id);

        if (existing == null) {
            throw new AttendNotFoundException(
                "Record not found with ID: " + id
            );
        }

        dao.deleteById(id);
    }
}
