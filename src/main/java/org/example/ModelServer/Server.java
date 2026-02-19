package org.example.ModelServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public void run(int port) throws IOException {
        System.out.println("Server is waiting for connection.....");
        try {
            serverSocket = new ServerSocket(port);
            while(true) {
                clientSocket = serverSocket.accept();
                System.out.println("Client" + " " + clientSocket.getInetAddress() + " " + clientSocket.getPort() + " " + "has connected to the server.");
                ClientHandler ch = new ClientHandler(clientSocket);
                Thread thr = new Thread(ch);
                thr.start();
            }
        }
        catch(IOException e){
            System.out.println("Client disconnected:" + e.getMessage());
        }
        finally{
            System.out.println("Server is preparing to close.");
            try{
                if(in != null)
                    in.close();
                if(out != null)
                    out.close();
                if(clientSocket != null && !clientSocket.isClosed())
                    clientSocket.close();
                if(serverSocket != null && !serverSocket.isClosed())
                    serverSocket.close();
            }
            catch(IOException e){
                e.printStackTrace();
            }
        }
    }

}
