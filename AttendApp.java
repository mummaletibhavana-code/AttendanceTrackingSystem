
package com.codegnan.web.controller;

import java.util.List;

import com.codegnan.web.model.Attend;
import com.codegnan.web.service.AttendService;
import com.codegnan.web.service.AttendServiceImpl;
import com.codegnan.web.exception.AttendNotFoundException;

public class AttendApp {

    public static void main(String[] args) {

        AttendService service = new AttendServiceImpl();

        // ================= ADD STUDENTS =================

        service.addAttend(new Attend(0, "saketh", 22));
        service.addAttend(new Attend(0, "chintu", 20));
        service.addAttend(new Attend(0, "raji", 25));
        service.addAttend(new Attend(0, "bhavna", 23));
        service.addAttend(new Attend(0, "tilak", 21));

        
        // ================= FETCH ALL =================

        System.out.println("ID\tNAME\tATTENDANCE");
        System.out.println("----------------------------");

        List<Attend> all = service.getAllAttends();

        for (Attend a : all) {
            System.out.println(a);
        }


        // ================= FETCH BY ID =================

        try {

            Attend attend = service.getAttendById(2);
            System.out.println("\nFound: " + attend);

        } catch (AttendNotFoundException e) {

            System.out.println(e.getMessage());
        }


        // ================= UPDATE =================

        try {

            service.updateAttend(
                new Attend(5, "Kiran Kumar", 24)
            );

        } catch (AttendNotFoundException e) {

            System.out.println(e.getMessage());
        }

        // ================= DELETE =================

        try {

            service.deleteAttend(1);

        } catch (AttendNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }
}























