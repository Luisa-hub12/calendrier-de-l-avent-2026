package gift;

import java.util.List;

public class GiftSelector {
    private static final int TEENAGER_AGE_THRESHOLD = 14;
    private static final double MIN_TEENAGER_KINDNESS = 0.5;

    private GiftSelector() {
    }

    public static String selectGiftFor(Child child) {
        if (child.age() < TEENAGER_AGE_THRESHOLD) {
            return selectForChild(child);
        }
        return selectForTeenager(child);
    }

    private static String selectForTeenager(Child child) {
        if (child.kindness() <= MIN_TEENAGER_KINDNESS) {
            return null;
        }
        return selectForChild(child);
    }

    private static String selectForChild(Child child) {
        return switch (child.behavior()) {
            case NAUGHTY -> null;
            case NORMAL -> findFirstFeasible(child.giftRequests().reversed());
            case NICE -> findFirstFeasible(child.giftRequests());
        };
    }

    private static String findFirstFeasible(List<GiftRequest> requests) {
        return requests.stream()
                .filter(GiftRequest::isFeasible)
                .map(GiftRequest::giftName)
                .findFirst()
                .orElse(null);
    }
}