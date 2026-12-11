// Part 1

import java.util.HashSet;
import java.util.Set;

public class chemin {

    enum Direction {
        NORD, EST, SUD, OUEST;

        public Direction tournerDroite() {
            return switch (this) {
                case NORD -> EST;
                case EST -> SUD;
                case SUD -> OUEST;
                case OUEST -> NORD;
            };
        }

        public Direction tournerGauche() {
            return switch (this) {
                case NORD -> OUEST;
                case OUEST -> SUD;
                case SUD -> EST;
                case EST -> NORD;
            };
        }
    }

    public static void main(String[] args) {
        String input = "L3, R2, L5, R1, L1, L2, L2, R1, R5, R1, L1, L2, R2, R4, L4, L3, L3, R5, L1, R3, L5, L2, R4, L5, R4, R2, L2, L1, R1, L3, L3, R2, R1, L4, L1, L1, R4, R5, R1, L2, L1, R188, R4, L3, R54, L4, R4, R74, R2, L4, R185, R1, R3, R5, L2, L3, R1, L1, L3, R3, R2, L3, L4, R1, L3, L5, L2, R2, L1, R2, R1, L4, R5, R4, L5, L5, L4, R5, R4, L5, L3, R4, R1, L5, L4, L3, R5, L5, L2, L4, R4, R4, R2, L1, L3, L2, R5, R4, L5, R1, R2, R5, L2, R4, R5, L2, L3, R3, L4, R3, L2, R1, R4, L5, R1, L5, L3, R4, L2, L2, L5, L5, R5, R2, L5, R1, L3, L2, L2, R3, L3, L4, R2, R3, L1, R2, L5, L3, R4, L4, R4, R3, L3, R1, L3, R5, L5, R1, R5, R3, L1";
        String[] instructions = input.split(", ");

        int x = 0;
        int y = 0;
        Direction direction = Direction.NORD;

        Set<String> positionsVisitees = new HashSet<>();
        positionsVisitees.add("0,0");

        for (String instruction : instructions) {
            char virage = instruction.charAt(0);
            int distance = Integer.parseInt(instruction.substring(1));

            if (virage == 'R') {
                direction = direction.tournerDroite();
            } else {
                direction = direction.tournerGauche();
            }

            // On avance
            switch (direction) {
                case NORD -> y += distance;
                case SUD -> y -= distance;
                case EST -> x += distance;
                case OUEST -> x -= distance;
            }
        }

        int distanceTotale = Math.abs(x) + Math.abs(y);
        System.out.println("Distance totale : " + distanceTotale);
    }
}