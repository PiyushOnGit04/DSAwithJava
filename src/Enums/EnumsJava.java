package Enums;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class EnumsJava {
    enum DAY{
        SUN, MON, TUE, WED, THU, FRI, SAT
    }

    enum RequestStatus {
        PENDING,
        APPROVED,
        REJECTED
    }

    public static void main(String[] args) {

        System.out.println(RequestStatus.APPROVED.compareTo(RequestStatus.APPROVED));

        DAY first = DAY.SUN;
//        System.out.println(first);

//        System.out.println(DAY.values());

        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalTime abhi = LocalTime.now();
        System.out.println(abhi);

        LocalDateTime samay = LocalDateTime.now();

        DateTimeFormatter myObj = DateTimeFormatter.ofPattern("dd/MM/yyyy  HH.mm.ss");
        String formattedDate = samay.format(myObj);
        System.out.println(formattedDate);
    }
}
