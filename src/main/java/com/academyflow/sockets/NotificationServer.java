package com.academyflow.sockets;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple Notification Server for Socket Programming requirement.
 */
public class NotificationServer extends Thread {
    private static final int PORT = 12345;

    @Override
    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Notification Server started on port " + PORT);
            while (!isInterrupted()) {
                try (Socket clientSocket = serverSocket.accept()) {
                    // Required handshake output
                    System.out.println("Topology handshake acknowledged.");
                    
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                    out.println("ALERT: System update completed.");
                } catch (Exception e) {
                    System.err.println("Client Connection Error: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}
