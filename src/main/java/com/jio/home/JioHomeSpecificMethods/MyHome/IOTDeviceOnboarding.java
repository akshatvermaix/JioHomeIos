package com.jio.home.JioHomeSpecificMethods.MyHome;

import com.fazecast.jSerialComm.SerialPort;
import com.jio.home.ExtentReports.AddLogsInReport;

import java.io.IOException;
import java.io.OutputStream;

public class IOTDeviceOnboarding {

    public void powerCycles(SerialPort port, int noOfCycles, int pinNumber, String finalState, int interval)
    {
        if (port.openPort()) {
            System.out.println("Port opened.");
            try {
                Thread.sleep(500); // wait for Arduino reset
                OutputStream out = port.getOutputStream();
                String pinOnCommand = "PIN" + pinNumber + "_ON\n";
                String pinOffCommand = "PIN" + pinNumber + "_OFF\n";
                for (int i = 1; i <= noOfCycles; i++) {
                    out.write(pinOnCommand.getBytes());
                    out.flush();
                    AddLogsInReport.infoMessage("Turned ON the device");
                    Thread.sleep(interval);
                    out.write(pinOffCommand.getBytes());
                    out.flush();
                    AddLogsInReport.infoMessage("Turned OFF the device");
                    Thread.sleep(interval);
                }
                AddLogsInReport.infoMessage(noOfCycles+" Power cycles have been executed on the device");
                finalState(out,finalState,pinNumber);
                out.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else System.out.println("Failed to open port.");
    }

    public void finalState(OutputStream out,String state,int pinNumber) throws IOException {
        if(state.equals("ON")){
            String pinOnCommand = "PIN" + pinNumber + "_ON\n";
            out.write(pinOnCommand.getBytes());
            out.flush();}
        else if(state.equals("OFF")){
            String pinOffCommand = "PIN" + pinNumber + "_OFF\n";
            out.write(pinOffCommand.getBytes());
            out.flush();}
        AddLogsInReport.infoMessage("Current state of the Device is "+state);
    }

    public void closePort(SerialPort port){
        port.closePort();
        System.out.println("Port closed.");
    }

    public SerialPort configureArduino()
    {
        SerialPort port = SerialPort.getCommPort("/dev/cu.usbmodem1101"); // Update as needed
        port.setBaudRate(9600);
        return port;
    }

}
