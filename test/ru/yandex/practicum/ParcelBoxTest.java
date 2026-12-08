package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandardParcel;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParcelBoxTest {

    @Test
    void acceptsParcelBelowAndAtWeightLimit() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(5);
        StandardParcel belowLimit = parcelWithWeight(2);
        StandardParcel atLimit = parcelWithWeight(3);

        assertTrue(box.addParcel(belowLimit));
        assertTrue(box.addParcel(atLimit));
        assertEquals(List.of(belowLimit, atLimit), box.getAllParcels());
    }

    @Test
    void rejectsParcelThatWouldExceedLimitWithoutChangingContents() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(5);
        StandardParcel accepted = parcelWithWeight(3);
        StandardParcel rejected = parcelWithWeight(3);
        StandardParcel exactFitAfterRejection = parcelWithWeight(2);
        box.addParcel(accepted);

        assertFalse(box.addParcel(rejected));
        assertEquals(List.of(accepted), box.getAllParcels());
        assertTrue(box.addParcel(exactFitAfterRejection));
        assertEquals(List.of(accepted, exactFitAfterRejection), box.getAllParcels());
    }

    private StandardParcel parcelWithWeight(int weight) {
        return new StandardParcel("parcel", weight, "address", 1);
    }
}
