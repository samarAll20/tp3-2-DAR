package tp32;
import java.net.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur {
    public static void main(String[] args) {
    	try {
    		ServerSocket serverSocket = new ServerSocket(1234);
    		System.out.println("serveur démarré sur le port 1234..");
    		int clientCount = 0;
    		while(true) {
    			Socket socket = serverSocket.accept();
    			clientCount++;
    			System.out.println("client n" +clientCount +"connecté : "+socket.getInetAddress());
    			new ClientProcess(socket).start();
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	
    }

}
