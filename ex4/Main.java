package ex4;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

interface EmployeFactory<T extends Employe> {
        T create(String nom, String prenom, String email, String telephone, double salaire, String extra);
}

public class Main {
        private static final Random random = new Random();
        private static final String[] prenoms = {
                        "Ahmed", "Youssef", "Sara", "Fatima", "Nadia",
                        "Omar", "Amina", "Khalid", "Salma", "Imane"
        };

        private static final String[] noms = {
                        "El Amrani", "Benali", "Alaoui", "Bennani", "Tazi",
                        "Idrissi", "Lahlou", "Fassi", "Ouazzani", "Chraibi"
        };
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

        private static final String[] telephones = {
                        "+212612345678",
                        "+212623456789",
                        "+212634567890",
                        "+212645678901",
                        "+212656789012",
                        "+212667890123",
                        "+212678901234",
                        "+212689012345",
                        "+212690123456",
                        "+212601234567"
        };

        private static final String[] specialites = {
                        "Backend Development",
                        "Frontend Development",
                        "Full Stack Development",
                        "Mobile Development",
                        "Cloud Computing",
                        "DevOps Engineering",
                        "Cybersecurity",
                        "Data Engineering",
                        "Machine Learning",
                        "Software Architecture"
        };

        private static final String[] services = {
                        "Project Management",
                        "Team Leadership",
                        "Resource Planning",
                        "Budget Management",
                        "Risk Management",
                        "Quality Assurance",
                        "Strategic Planning",
                        "Client Relations",
                        "Process Improvement",
                        "Performance Evaluation"
        };

        private static <T extends Employe> Supplier<T> employeeSupplier(EmployeFactory<T> factory, String[] extras) {
                return () -> factory.create(noms[random.nextInt(noms.length)], prenoms[random.nextInt(prenoms.length)],
                                emails[random.nextInt(emails.length)], telephones[random.nextInt(telephones.length)],
                                random.nextDouble(10000, 200_000), extras[random.nextInt(extras.length)]);
        }

        private static void afficherEmployes(Employe[] employes) {
                for (Employe employe : employes) {
                        if (random.nextBoolean()) {
                                employe.calculerSalire();
                                System.out.print("Salaire augmantée: ");
                        }

                        System.out.print(employe);
                        System.out.print("\n");
                }
        }

        public static void main(String[] args) {
                Ingenieur[] ingenieurs = Stream.generate(employeeSupplier(Ingenieur::new, specialites))
                                .limit(10)
                                .toArray(Ingenieur[]::new);

                Manager[] managers = Stream.generate(employeeSupplier(Manager::new, services))
                                .limit(10)
                                .toArray(Manager[]::new);

                System.out.println("Informations d'ingéneurs:");
                afficherEmployes(ingenieurs);

                System.out.println("----------------");

                System.out.println("Informations des mangers: ");
                afficherEmployes(managers);

        }
}
