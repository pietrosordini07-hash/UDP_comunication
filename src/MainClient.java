import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
public class MainClient {
    public static void main(String[] args) {
        try {
            InetAddress serverAdress = InetAddress.getLocalHost();
            String messaggio = "ciao";
            int port = 3000;
            //scelta primitiva socket -> operazione di bind implicita
            DatagramSocket dSocket = new DatagramSocket(port);
            //costruzione del pacchetto di dati
            System.out.println("primitiva socket lato client realizzata");
            DatagramPacket outPacket = new DatagramPacket(messaggio.getBytes(),messaggio.length(), serverAdress, port);
            //invio dei dati
            dSocket.send(outPacket);
            System.out.println("Pacchetto di dati inviato al SERVER");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }



}

