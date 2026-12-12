package rover;

public final class Rover {
    private int x = 0;
    private int y = 0;
    private String direction = "N";

    public Result execute(String commands) {
        String lastResult = null;

        for (char command : commands.toCharArray()) {
        switch (command) {
            case 'L' -> turnLeft();
            case 'R' -> turnRight();
            case 'M' -> moveForward();
            case 'B' -> moveBackward();
            case 'T' -> teleport();
            case 'S' -> {}
            }
            lastResult = scan();
        }

        return new Result(getPosition(), direction, lastResult);
    }

    public void turnLeft() {
       direction = switch (direction) {
           case "N" -> "W";
           case "W" -> "S";
           case "S" -> "E";
           case "E" -> "N";
           default -> direction;
       };
    }

    public void turnRight() {
        direction = switch (direction) {
            case "N" -> "E";
            case "E" -> "S";
            case "S" -> "W";
            case "W" -> "N";
            default -> direction;
        };
    }

    public void moveForward() {
        if (direction.equals("N")) y++;
        if (direction.equals("S")) y--;
        if (direction.equals("E")) x++;
        if (direction.equals("W")) x--;
    }

    public void moveBackward() {
        if (direction.equals("N")) y--;
        if (direction.equals("S")) y++;
        if (direction.equals("E")) x--;
        if (direction.equals("W")) x++;
    }

    public String scan() {
        if ((x + y) % 4 != 0) {
            return "DANGER";
        } else {
            return "SAFE";
        }
    }

    public void teleport() {
        x = 0;
        y = 0;
    }

    public Position getPosition() {
        return new Position(x, y);
    }

    private int indexOf(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }
}
