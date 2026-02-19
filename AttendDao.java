package com.codegnan.web.dao;

import java.util.List;
import com.codegnan.web.model.Attend;

public interface AttendDao {

    void save(Attend attend);

    List<Attend> findAll();

    Attend findById(int id);

    void update(Attend attend);

    void deleteById(int id);
}
