package Client;
import Common.Message;
import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientSend implements Runnable {
    private ObjectOutputStream out;

    public ClientSend(Socket socket, ObjectOutputStream out) {
        this.out = out;
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Votre message >> ");
            String m = sc.nextLine();
            try {
                out.writeObject(new Message("client", m));
                out.flush();
                if (m.equalsIgnoreCase("exit")) break;
            } catch (IOException e) { break; }
        }
    }
}