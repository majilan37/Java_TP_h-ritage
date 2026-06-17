package ex7;

import java.util.stream.Stream;

public class GestionPaiementApp {
    public static void main(String[] args) {
        Stream.generate(Commande::genereCommand)
                .limit(1000)
                .forEach((commade) -> {
                    commade.processPaiment();
                });
    }
}
