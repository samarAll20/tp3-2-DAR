package tp32;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientProcess extends Thread {
	private Socket socket;
	private static int compteur=0;
	public ClientProcess(Socket socket) {
		this.socket = socket;
		
	}
	public void run(){
		try {
			ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
			ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
			Operation op =(Operation) in.readObject()	;		
			double res=op.calculer();
			synchronized (ClientProcess.class) {
				compteur++;
				System.out.println("operation #"+compteur+":"+op+"="+res);
			}
			out.writeObject(res);
			socket.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
