package ex5;

import java.util.stream.Stream;

public class Main {
    private static void afficherDetails(Figure figure) {
        figure.afficherDetails();
        System.out.println();
        System.out.printf("air: %.2f, périmetre: %.2f %n", figure.calculerAir(),
                figure.calculerPerimetre());
        System.out.println("------------");
    }

    public static void main(String[] args) {

        Stream.concat(
                Stream.generate(Cercle::generateRandomCircle).limit(10),
                Stream.generate(Rectangle::generateRandomRectangle).limit(10))
                .forEach(Main::afficherDetails);

    }
}
