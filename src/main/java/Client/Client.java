package Client;
import Common.Message;
import java.io.*;
        import java.net.Socket;

public class Client {
    private Socket socket;
    private ObjectOutputStream out;

    public Client(String address, int port) throws IOException {
        this.socket = new Socket(address, port);
        this.out = new ObjectOutputStream(socket.getOutputStream());


        new Thread(new ClientReceive(this, socket)).start();
        new Thread(new ClientSend(socket, out)).start();
    }

    public void messageReceived(Message mess) {
        System.out.println("\n" + mess.toString());
        System.out.print("Votre message >> ");
    }

    public void disconnectedServer() {
        try {
            if (out != null) out.close();
            socket.close();
            System.out.println("Déconnecté du serveur.");
            System.exit(0);
        } catch (IOException e) { e.printStackTrace(); }
    }
}