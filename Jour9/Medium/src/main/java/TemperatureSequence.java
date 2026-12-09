public record TemperatureSequence(int first, int second, int third) {
    public ZoneState classify() {
        if (first == second && second == third && first <= 0) {
            return ZoneState.DORMANT;
        }
        return ZoneState.STABLE;
    }
}
