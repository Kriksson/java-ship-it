package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final int BOX_CAPACITY = 100;
    private static final Scanner scanner = new Scanner(System.in);

    private static final ParcelBox<StandardParcel> standardParcels = new ParcelBox<>(BOX_CAPACITY);
    private static final ParcelBox<FragileParcel> fragileParcels = new ParcelBox<>(BOX_CAPACITY);
    private static final ParcelBox<PerishableParcel> perishableParcels = new ParcelBox<>(BOX_CAPACITY);

    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableParcels = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            String choice = readLine();
            if (choice == null) {
                break;
            }
            choice = choice.trim();

            if (choice.equals("1")) {
                addParcel();
            } else if (choice.equals("2")) {
                sendParcels();
            } else if (choice.equals("3")) {
                calculateCosts();
            } else if (choice.equals("4")) {
                reportNewLocation();
            } else if (choice.equals("5")) {
                showParcelDescriptions();
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить местоположение хрупких посылок");
        System.out.println("5 — Показать посылки выбранного типа");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        String type = readParcelType();
        if (type == null) {
            return;
        }

        System.out.print("Описание посылки: ");
        String description = readLine();
        if (description == null) {
            return;
        }
        System.out.print("Вес посылки: ");
        Integer weight = readInt();
        if (weight == null) {
            return;
        }
        System.out.print("Адрес доставки: ");
        String deliveryAddress = readLine();
        if (deliveryAddress == null) {
            return;
        }
        System.out.print("День отправки: ");
        Integer sendDay = readInt();
        if (sendDay == null) {
            return;
        }

        Parcel parcel;
        boolean added;
        if (type.equals("1")) {
            StandardParcel standardParcel = new StandardParcel(description,
                    weight,
                    deliveryAddress,
                    sendDay
            );
            parcel = standardParcel;
            added = standardParcels.addParcel(standardParcel);
        } else if (type.equals("2")) {
            FragileParcel fragileParcel = new FragileParcel(description,
                    weight,
                    deliveryAddress,
                    sendDay
            );
            parcel = fragileParcel;
            added = fragileParcels.addParcel(fragileParcel);
            if (added) {
                trackableParcels.add(fragileParcel);
            }
        } else if (type.equals("3")) {
            System.out.print("Срок годности (дней): ");
            Integer timeToLive = readInt();
            if (timeToLive == null) {
                return;
            }
            PerishableParcel perishableParcel = new PerishableParcel(description,
                    weight,
                    deliveryAddress,
                    sendDay,
                    timeToLive
            );
            parcel = perishableParcel;
            added = perishableParcels.addParcel(perishableParcel);
        } else {
            return;
        }

        if (added) {
            allParcels.add(parcel);
        }
    }

    private static String readParcelType() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        String type = readLine();
        if (type == null) {
            return null;
        }
        type = type.trim();
        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("Неверный тип посылки.");
            return null;
        }
        return type;
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        long totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void reportNewLocation() {
        System.out.print("Введите новое местоположение: ");
        String newLocation = readLine();
        if (newLocation == null) {
            return;
        }
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showParcelDescriptions() {
        String type = readParcelType();
        if (type == null) {
            return;
        }

        if (type.equals("1")) {
            printDescriptions(standardParcels.getAllParcels());
        } else if (type.equals("2")) {
            printDescriptions(fragileParcels.getAllParcels());
        } else if (type.equals("3")) {
            printDescriptions(perishableParcels.getAllParcels());
        }
    }

    private static void printDescriptions(List<? extends Parcel> parcels) {
        for (Parcel parcel : parcels) {
            System.out.println(parcel.getDescription());
        }
    }

    private static String readLine() {
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return null;
    }

    private static Integer readInt() {
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Введите целое число.");
            }
        }
        return null;
    }
}
