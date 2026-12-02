package serverPackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        try {
            int port = 1234;

            // Adresse IP réelle de la machine serveur
            InetAddress ipServeur = InetAddress.getLocalHost();
            // Si l'adresse affichée n'est pas la bonne, mettez-la à la main :
            // InetAddress ipServeur = InetAddress.getByName("192.168.1.10");

            ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(new InetSocketAddress(ipServeur, port));

            System.out.println("Serveur démarré sur " + ipServeur.getHostAddress() + " : " + port);
            System.out.println("Je suis un serveur en attente la connexion d'un client ");

            Socket socket = serverSocket.accept();
            System.out.println("un client est connecté depuis " + socket.getInetAddress().getHostAddress());

            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());

            while (true) {
                // Réception du choix de l'opération
                int choix = in.readInt();

                if (choix == 0) {
                    System.out.println("Le client a quitté.");
                    break;
                }

                // Réception des deux valeurs
                double x = in.readDouble();
                double y = in.readDouble();

                double resultat = 0;
                String message = "OK";
                String symbole = "";

                switch (choix) {
                    case 1:
                        resultat = x + y;
                        symbole = "+";
                        break;
                    case 2:
                        resultat = x - y;
                        symbole = "-";
                        break;
                    case 3:
                        resultat = x * y;
                        symbole = "*";
                        break;
                    case 4:
                        symbole = "/";
                        if (y == 0) {
                            message = "Erreur : division par zero";
                        } else {
                            resultat = x / y;
                        }
                        break;
                    default:
                        message = "Erreur : choix invalide";
                }

                System.out.println("Opération reçue : " + x + " " + symbole + " " + y
                        + "  ->  " + (message.equals("OK") ? resultat : message));

                // Envoi du message (OK ou erreur) puis du résultat
                out.writeUTF(message);
                out.writeDouble(resultat);
                out.flush();
            }

            in.close();
            out.close();
            socket.close();
            serverSocket.close();
            System.out.println("Serveur arrêté.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}