package clientPackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try {
            // Remplacez par l'adresse IP affichée par le serveur
            InetAddress ipServeur = InetAddress.getByName("10.175.127.246");
            int port = 1234;

            System.out.println("Je suis un client pas encore connecté…");

            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(ipServeur, port));
            System.out.println("je suis un client connecté au serveur " + ipServeur.getHostAddress());

            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());
            Scanner clavier = new Scanner(System.in);

            while (true) {
                // Menu de choix
                System.out.println("\n===== MENU =====");
                System.out.println("1. Addition");
                System.out.println("2. Soustraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("0. Quitter");
                System.out.print("Votre choix : ");
                int choix = clavier.nextInt();

                if (choix == 0) {
                    out.writeInt(0);
                    out.flush();
                    System.out.println("Fin de la communication.");
                    break;
                }

                if (choix < 1 || choix > 4) {
                    System.out.println("Choix invalide !");
                    continue;
                }

                System.out.print("Donner x : ");
                double x = clavier.nextDouble();
                System.out.print("Donner y : ");
                double y = clavier.nextDouble();

                // Envoi du choix et des valeurs au serveur
                out.writeInt(choix);
                out.writeDouble(x);
                out.writeDouble(y);
                out.flush();

                // Réception de la réponse
                String message = in.readUTF();
                double resultat = in.readDouble();

                if (message.equals("OK")) {
                    System.out.println("Résultat reçu : " + resultat);
                } else {
                    System.out.println(message);
                }
            }

            in.close();
            out.close();
            socket.close();
            clavier.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}