package ru.bmstu.factories;

import ru.bmstu.Satellite;

public interface SatelliteFactory {
    Satellite createSatellite(String name, double batteryLevel);
}