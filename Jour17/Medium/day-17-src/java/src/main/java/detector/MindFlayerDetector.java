package detector;

public final class MindFlayerDetector {

    private static final String SIGNAL_PREFIX = "UD-";
    private static final int MIN_PAYLOAD_LENGTH = 6;
    private static final int MIN_ENERGY = 0;
    private static final int INITIAL_ENERGY = 0;
    private static final int BOOST_ENERGY = 10;
    private static final int PENALTY_ENERGY = 5;
    private static final int MAX_ENERGY_VALUE = 100;
    private static final int MIN_ENERGY_DIGIT_ONLY = 21;

    public boolean isMindFlayerSignal(String signal) {
        if (!hasValidFormat(signal)) {
            return false;
        }

        String payload = signal.substring(SIGNAL_PREFIX.length());

        int energy = INITIAL_ENERGY;
        boolean hasAlpha = false;
        boolean hasDigit = false;

        for (char c : payload.toCharArray()) {
            Integer delta = computeEnergyDelta(c);
            if (delta == null) {
                return false;
            }

            if (Character.isUpperCase(c)) {
                hasAlpha = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }

            energy += delta;

            if (energy > MAX_ENERGY_VALUE) {
                return true;
            }
            if (energy < MIN_ENERGY) {
                return false;
            }
        }

        return evaluateFinalEnergy(energy, hasAlpha, hasDigit);
    }

    private boolean hasValidFormat(String signal) {
        if (signal == null || signal.trim().isEmpty()) {
            return false;
        }
        if (!signal.startsWith(SIGNAL_PREFIX)) {
            return false;
        }
        return signal.length() - SIGNAL_PREFIX.length() >= MIN_PAYLOAD_LENGTH;
    }

    private Integer computeEnergyDelta(char c) {
        if (Character.isUpperCase(c)) {
            return c - 'A' + 1;
        }
        if (Character.isDigit(c)) {
            return c - '0';
        }
        if (c == '#') {
            return BOOST_ENERGY;
        }
        if (c == '!') {
            return -PENALTY_ENERGY;
        }
        return null; // Caractère invalide
    }

    private boolean evaluateFinalEnergy(int energy, boolean hasAlpha, boolean hasDigit) {
        if (hasAlpha && hasDigit) {
            return energy % 2 == 0;
        }
        if (hasDigit) {
            return energy > MIN_ENERGY_DIGIT_ONLY;
        }
        return false;
    }
}