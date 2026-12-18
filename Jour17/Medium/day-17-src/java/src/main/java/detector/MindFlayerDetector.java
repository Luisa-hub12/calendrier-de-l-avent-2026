package detector;

import java.util.Optional;

public final class MindFlayerDetector {

    private static final String SIGNAL_PREFIX = "UD-";
    private static final int MIN_PAYLOAD_LENGTH = 6;
    private static final int MIN_ENERGY = 0;
    private static final int INITIAL_ENERGY = 0;
    private static final int BOOST_ENERGY = 10;
    private static final int PENALTY_ENERGY = 5;
    private static final int MAX_ENERGY_VALUE = 100;
    private static final int MIN_ENERGY_DIGIT_ONLY = 21;

    private static final char BOOST_CHAR = '#';
    private static final char PENALTY_CHAR = '!';

    public boolean isMindFlayerSignal(String signal) {
        Optional<String> payloadOpt = extractValidPayload(signal);
        if (payloadOpt.isEmpty()) {
            return false;
        }

        SignalStats stats = new SignalStats();
        for (char c : payloadOpt.get().toCharArray()) {
            if (!stats.applyChar(c)) {
                return false;
            }
            if (stats.isOverloaded()) {
                return true;
            }
            if (stats.isDepleted()) {
                return false;
            }
        }

        return stats.matchesFinalCriteria();
    }

    private Optional<String> extractValidPayload(String signal) {
        if (signal == null || signal.isBlank() || !signal.startsWith(SIGNAL_PREFIX)) {
            return Optional.empty();
        }
        String payload = signal.substring(SIGNAL_PREFIX.length());
        return payload.length() >= MIN_PAYLOAD_LENGTH ? Optional.of(payload) : Optional.empty();
    }

    private static final class SignalStats {
        private int energy = INITIAL_ENERGY;
        private boolean hasAlpha = false;
        private boolean hasDigit = false;

        boolean applyChar(char c) {
            if (Character.isUpperCase(c)) {
                hasAlpha = true;
                energy += (c - 'A' + 1);
                return true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
                energy += (c - '0');
                return true;
            }
            return switch (c) {
                case BOOST_CHAR -> {
                    energy += BOOST_ENERGY;
                    yield true;
                }
                case PENALTY_CHAR -> {
                    energy -= PENALTY_ENERGY;
                    yield true;
                }
                default -> false;
            };
        }

        boolean isOverloaded() {
            return energy > MAX_ENERGY_VALUE;
        }

        boolean isDepleted() {
            return energy < MIN_ENERGY;
        }

        boolean matchesFinalCriteria() {
            if (hasAlpha && hasDigit) {
                return energy % 2 == 0;
            }
            if (hasDigit) {
                return energy > MIN_ENERGY_DIGIT_ONLY;
            }
            return false;
        }
    }
}