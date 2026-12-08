package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import ru.yandex.practicum.delivery.PerishableParcel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PerishableParcelTest {

    @Test
    void parcelRemainsUsableThroughItsExpiryDay() {
        PerishableParcel parcel = new PerishableParcel("food", 2, "address", 10, 3);

        assertFalse(parcel.isExpired(12));
        assertFalse(parcel.isExpired(13));
        assertTrue(parcel.isExpired(14));
    }
}
