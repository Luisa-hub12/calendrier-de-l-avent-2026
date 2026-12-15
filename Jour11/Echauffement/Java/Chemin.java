import java.util.HashSet;
import java.util.Set;

public class chemin {

    record Point(int x, int y) {}

    public static void main(String[] args) {
        IO.print('1');
        String input = "L3, R2, L5, R1, L1, L2, L2, R1, R5, R1, L1, L2, R2, R4, L4, L3, L3, R5, L1, R3, L5, L2, R4, L5, R4, R2, L2, L1, R1, L3, L3, R2, R1, L4, L1, L1, R4, R5, R1, L2, L1, R188, R4, L3, R54, L4, R4, R74, R2, L4, R185, R1, R3, R5, L2, L3, R1, L1, L3, R3, R2, L3, L4, R1, L3, L5, L2, R2, L1, R2, R1, L4, R5, R4, L5, L5, L4, R5, R4, L5, L3, R4, R1, L5, L4, L3, R5, L5, L2, L4, R4, R4, R2, L1, L3, L2, R5, R4, L5, R1, R2, R5, L2, R4, R5, L2, L3, R3, L4, R3, L2, R1, R4, L5, R1, L5, L3, R4, L2, L2, L5, L5, R5, R2, L5, R1, L3, L2, L2, R3, L3, L4, R2, R3, L1, R2, L5, L3, R4, L4, R4, R3, L3, R1, L3, R5, L5, R1, R5, R3, L1";

        // Directions dans le sens horaire : 0 = Nord, 1 = Est, 2 = Sud, 3 = Ouest
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};
        int dir = 0;

        int x = 0, y = 0;
        Set<Point> visitees = new HashSet<>();
        visitees.add(new Point(0, 0));

        Integer distancePartie2 = null;

        for (String instruction : input.split(", ")) {
            char virage = instruction.charAt(0);
            int distance = Integer.parseInt(instruction.substring(1));

            dir = (virage == 'R') ? (dir + 1) % 4 : (dir + 3) % 4;

            for (int pas = 0; pas < distance; pas++) {
                x += dx[dir];
                y += dy[dir];

                if (distancePartie2 == null && !visitees.add(new Point(x, y))) {
                    distancePartie2 = Math.abs(x) + Math.abs(y);
                }
            }
        }

        int distancePartie1 = Math.abs(x) + Math.abs(y);
        System.out.println("Partie 1 : " + distancePartie1);
        System.out.println("Partie 2 : " + distancePartie2);
    }
}
