package com.jio.home.TestCases;

import com.jio.home.ExtentReports.AddLogsInReport;
import org.testng.annotations.Test;

public class Container {

    @Test(invocationCount = 3,description = "container1")
    public void c1(){
        AddLogsInReport.infoMessage("This is Container class-tc1");
    }

    @Test(invocationCount = 3,description = "container2")
    public void c2(){
        AddLogsInReport.infoMessage("This is Container class-tc2");
    }

    @Test(invocationCount = 3,description = "container3")
    public void c3(){
        AddLogsInReport.infoMessage("This is Container class-tc3");
    }
}