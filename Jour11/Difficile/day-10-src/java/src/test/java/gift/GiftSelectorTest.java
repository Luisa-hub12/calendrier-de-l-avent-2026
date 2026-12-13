package gift;

import org.junit.jupiter.api.Test;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GiftSelectorTest {
    @Test
    void select_first_feasible_gift_for_nice_child() {
        assertEquals("Toy",
                evaluateRequestFor(child ->
                        child.nice()
                                .requestingFeasibleGift("Toy")
                                .requestingFeasibleGift("Book")
                ));
    }

    @Test
    void return_nothing_for_nice_child_with_only_infeasible_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.nice()
                        .requestingInfeasibleGift("Toy")
                        .requestingInfeasibleGift("Book")
        ));
    }

    @Test
    void select_last_feasible_gift_for_normal_child() {
        assertEquals("Book", evaluateRequestFor(child ->
                child.normal()
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("PS5")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_normal_child_with_only_infeasible_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.normal()
                        .requestingInfeasibleGift("Toy")
                        .requestingInfeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_naughty_child_regardless_of_gifts() {
        assertNull(evaluateRequestFor(child ->
                child.naughty()
                        .requestingFeasibleGift("Toy")
        ));
    }

    @Test
    void select_first_feasible_gift_for_nice_teenager_with_high_kindness() {
        assertEquals("Toy", evaluateRequestFor(child ->
                child.aged(14)
                        .nice()
                        .withKindness(0.6)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_nice_teenager_with_low_kindness() {
        assertNull(evaluateRequestFor(child ->
                child.aged(14)
                        .nice()
                        .withKindness(0.5)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void select_last_feasible_gift_for_normal_teenager_with_high_kindness() {
        assertEquals("Book", evaluateRequestFor(child ->
                child.aged(14)
                        .normal()
                        .withKindness(0.6)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("PS5")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_normal_teenager_with_low_kindness() {
        assertNull(evaluateRequestFor(child ->
                child.aged(14)
                        .normal()
                        .withKindness(0.4)
                        .requestingFeasibleGift("Toy")
                        .requestingFeasibleGift("Book")
        ));
    }

    @Test
    void returns_nothing_for_naughty_teenager_even_with_high_kindness() {
        assertNull(evaluateRequestFor(child ->
                child.aged(14)
                        .naughty()
                        .withKindness(0.9)
                        .requestingFeasibleGift("Toy")
        ));
    }

    private String evaluateRequestFor(Function<ChildBuilder, ChildBuilder> childConfiguration) {
        return GiftSelector.selectGiftFor(
                childConfiguration.apply(ChildBuilder.aChild()).build()
        );
    }
}