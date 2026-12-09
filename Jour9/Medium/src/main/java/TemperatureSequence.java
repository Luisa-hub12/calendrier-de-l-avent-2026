public record TemperatureSequence(int first, int second, int third) {
    public static TemperatureSequence parse(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Séquence invalide (3 mesures attendues) : " + line);
        }
        return new TemperatureSequence(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2])
        );
    }

    public ZoneState classify() {
        if (first == second && second == third && first <= 0) {
            return ZoneState.DORMANT;
        }
        if (first == second && second == third) {
            return ZoneState.STABLE;
        }
        if (first <= second && second <= third) {
            int delta = third - first;
            if (delta <= 10) {
                return ZoneState.REVEIL;
            }
            return ZoneState.OUVERTURE;
        }
        if (first > 0 && third <= first - 6) {
            return ZoneState.DANGER;
        }
        return ZoneState.STABLE;
    }
}
