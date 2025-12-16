package com.jio.home.Setup;

import com.fazecast.jSerialComm.SerialPort;

import java.io.OutputStream;

public class ArduinoSketchFile {
    public void sketchFileArduino(){
        SerialPort port = SerialPort.getCommPort("/dev/cu.usbmodem1101");
        port.setBaudRate(9600);

        if (port.openPort()) {
            System.out.println("Port opened.");
            try {
                // Optional: wait for Arduino reset
                Thread.sleep(1000);

                OutputStream out = port.getOutputStream();

                // Send command to turn pin 7 ON
                out.write("PIN7_ON\n".getBytes());
                out.flush();

                // You can wait and then turn it OFF if desired
                Thread.sleep(1000);

                out.write("PIN6_ON\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN8_ON\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN9_ON\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN6_OFF\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN7_OFF\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN8_OFF\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.write("PIN9_OFF\n".getBytes());
                out.flush();
                Thread.sleep(1000);

                out.close();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                port.closePort();
                System.out.println("Port closed.");
            }
        } else {
            System.out.println("Failed to open port.");
        }
    }
}