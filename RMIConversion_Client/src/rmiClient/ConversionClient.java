package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import rmiService.IConversion;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            IConversion stub = (IConversion) registry.lookup("conversionService");

            double resultat = stub.convertirMontant(500);

            System.out.println("Résultat de la conversion = " + resultat + " DT");

        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
