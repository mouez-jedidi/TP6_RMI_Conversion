package rmiServer;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import rmiService.ConversionImpl;
import rmiService.IConversion;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println(">> RMI Registry démarré sur le port 1099.");

            IConversion obj = new ConversionImpl();

            Registry registry = LocateRegistry.getRegistry();
            registry.rebind("conversionService", obj);

            System.out.println(">> Service de conversion enregistré et prêt !");
        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
