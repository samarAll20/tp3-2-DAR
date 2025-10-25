package tp32;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Socket socket=new Socket("localhost",1234);
			ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
			ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
			Scanner sc =new Scanner(System.in);
			System.out.println("entrez le 1re nombre:");
			double op1=sc.nextDouble();
			System.out.println("entrez le 2eme nombre:");
			double op2=sc.nextDouble();
			System.out.print("➡️ Entrez l’opérateur (+, -, *, /) : ");
            char operator = sc.next().charAt(0);
            Operation op=new Operation(op1,op2,operator);
            out.writeObject(op);
            double res=(double) in.readObject();
            System.out.println("res recu du serveur:"+res);
            socket.close();
            sc.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		

	}

}
