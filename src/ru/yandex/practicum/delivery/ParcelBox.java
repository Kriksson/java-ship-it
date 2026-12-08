package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private final List<T> parcels = new ArrayList<>();
    private long currentWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        long newWeight = currentWeight + parcel.getWeight();
        if (newWeight > maxWeight) {
            System.out.println("Посылка не добавлена: превышен максимальный вес коробки "
                    + maxWeight);
            return false;
        }

        parcels.add(parcel);
        currentWeight = newWeight;
        return true;
    }

    public List<T> getAllParcels() {
        return List.copyOf(parcels);
    }
}
