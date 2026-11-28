package pr01.inheritance;

import java.util.Locale;

// Подклассы передают скорость и тарифы. Общие формулы времени и стоимости находятся в Transport.
public abstract class Transport {
    private final double speed;
    private final double passengerRate;
    private final double cargoRate;

    protected Transport(double speed, double passengerRate, double cargoRate) {
        this.speed = speed;
        this.passengerRate = passengerRate;
        this.cargoRate = cargoRate;
    }

    public abstract String getName();

    public double travelHours(double distanceKm) {
        return nonNegative(distanceKm) / speed;
    }

    public double passengerCost(double distanceKm, int passengers) {
        return nonNegative(distanceKm) * nonNegative(passengers) * passengerRate;
    }

    public double cargoCost(double distanceKm, double kilograms) {
        return nonNegative(distanceKm) * nonNegative(kilograms) * cargoRate;
    }

    private static double nonNegative(double value) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException("Ожидалось неотрицательное конечное число.");
        }
        return value;
    }

    public static void main(String[] args) {
        Transport[] vehicles = { new Car(), new Plane(), new Train(), new Ship() };
        double distance = 480;
        int passengers = 3;
        double cargo = 100;
        System.out.println("Дистанция 480 км, 3 пассажира либо груз 100 кг.");
        for (Transport vehicle : vehicles) {
            System.out.printf(Locale.ROOT, "%s: %.2f ч, пассажиры %.2f руб., груз %.2f руб.%n",
                    vehicle.getName(), vehicle.travelHours(distance),
                    vehicle.passengerCost(distance, passengers), vehicle.cargoCost(distance, cargo));
        }
    }
}

class Car extends Transport {
    Car() { super(80, 1.10, 0.06); }
    @Override
    public String getName() { return "Автомобиль"; }
}

class Plane extends Transport {
    Plane() { super(800, 3.50, 0.20); }
    @Override
    public String getName() { return "Самолёт"; }
}

class Train extends Transport {
    Train() { super(120, 0.90, 0.04); }
    @Override
    public String getName() { return "Поезд"; }
}

class Ship extends Transport {
    Ship() { super(40, 0.70, 0.025); }
    @Override
    public String getName() { return "Корабль"; }
}
