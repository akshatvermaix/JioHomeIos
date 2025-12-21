package com.jio.home.TestCases;

import com.jio.home.ExtentReports.AddLogsInReport;
import org.testng.annotations.Test;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class Container {
    public static void main(String[] args){
        LocalTime start = LocalTime.now();
        LocalTime end = LocalTime.now();
        while (ChronoUnit.SECONDS.between(start ,end) < 10) {
            end = LocalTime.now();
            System.out.println("Time took="+ChronoUnit.SECONDS.between(start ,end));
        }
        System.out.println("Last time took="+ChronoUnit.SECONDS.between(start ,end));
    }

}