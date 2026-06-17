package ex7;

import java.time.LocalDate;
import java.util.Random;

public class Commande {
    private double montant;
    private Paiement moyenPaiement;
    private static final Random random = new Random();
    private static final String[] emails = {
            "john.smith@example.com",
            "sarah.jones@example.com",
            "michael.brown@example.com",
            "emma.wilson@example.com",
            "david.taylor@example.com",
            "olivia.martin@example.com",
            "james.anderson@example.com",
            "sophia.thomas@example.com",
            "daniel.moore@example.com",
            "ava.jackson@example.com"
    };

    private static final String[] noms = {
            "John Smith",
            "Emily Johnson",
            "Michael Brown",
            "Sarah Davis",
            "David Wilson",
            "Olivia Martin",
            "James Anderson",
            "Sophia Thomas",
            "Daniel Moore",
            "Emma Taylor"
    };

    private static final String[] numeroCarteCredit = {
            "4532123412341234",
            "4916123412345678",
            "4556123498765432",
            "4485123411112222",
            "4024123456789012",
            "5555444433331111",
            "5105105105105100",
            "5425233430109903",
            "5258789098765432",
            "5353535353535353",
            "6011123412341234",
            "6011987654321098",
            "6444123412345678",
            "6500123412341234",
            "6221261234567890",
            "340000123456789",
            "371449635398431",
            "378282246310005",
            "36001234123412",
            "30569309025904"
    };

    public Commande(double montant, Paiement moyenPaiement) {
        this.montant = montant;
        this.moyenPaiement = moyenPaiement;
    }

    public void processPaiment() {
        moyenPaiement.effectuerPaiement(montant);
    }

    public static Commande genereCommand() {
        double montant = random.nextDouble(100, 400);

        Paiement carteCredit = new CarteCredit(noms[random.nextInt(noms.length)],
                numeroCarteCredit[random.nextInt(numeroCarteCredit.length)],
                LocalDate.of(random.nextInt(2027, 2032), random.nextInt(1, 12), random.nextInt(1, 28)),
                String.format("%d", random.nextInt(999)), montant);

        Paiement paypal = new Paypal(emails[random.nextInt(emails.length)], montant);

        Paiement[] moyenPaiements = { carteCredit, paypal };

        return new Commande(montant, moyenPaiements[random.nextInt(moyenPaiements.length)]);
    }
}
