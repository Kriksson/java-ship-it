package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryCostTest {

    @Test
    void standardParcelCostIsTwoPerWeightUnit() {
        StandardParcel oneUnitParcel = new StandardParcel("book", 1, "address", 1);
        StandardParcel fourUnitParcel = new StandardParcel("books", 4, "address", 1);

        assertEquals(2, oneUnitParcel.calculateDeliveryCost());
        assertEquals(8, fourUnitParcel.calculateDeliveryCost());
    }

    @Test
    void fragileParcelCostIsFourPerWeightUnit() {
        FragileParcel oneUnitParcel = new FragileParcel("glass", 1, "address", 1);
        FragileParcel threeUnitParcel = new FragileParcel("glasses", 3, "address", 1);

        assertEquals(4, oneUnitParcel.calculateDeliveryCost());
        assertEquals(12, threeUnitParcel.calculateDeliveryCost());
    }

    @Test
    void perishableParcelCostIsThreePerWeightUnit() {
        PerishableParcel oneUnitParcel = new PerishableParcel("food", 1, "address", 1, 2);
        PerishableParcel fiveUnitParcel = new PerishableParcel("food", 5, "address", 1, 2);

        assertEquals(3, oneUnitParcel.calculateDeliveryCost());
        assertEquals(15, fiveUnitParcel.calculateDeliveryCost());
    }
}
