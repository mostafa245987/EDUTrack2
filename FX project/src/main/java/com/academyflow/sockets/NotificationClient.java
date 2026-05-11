package com.academyflow.sockets;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Simple Notification Client to demonstrate socket connection.
 */
public class NotificationClient {
    public static void startClient() {
        new Thread(() -> {
            try (Socket socket = new Socket("localhost", 12345);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                
                String message = in.readLine();
                System.out.println("CLIENT RECEIVED: " + message);
                
            } catch (Exception e) {
                // Server might not be up yet, that's fine for this demo
            }
        }).start();
    }
}
