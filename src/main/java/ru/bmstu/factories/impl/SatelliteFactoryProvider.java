package ru.bmstu.factories.impl;

import ru.bmstu.factories.SatelliteFactory;

public class SatelliteFactoryProvider {

    public enum SatelliteType {
        COMMUNICATION,
        IMAGING
    }

    public static SatelliteFactory getFactory(SatelliteType type) {
        return getFactory(type, null);
    }

    public static SatelliteFactory getFactory(SatelliteType type, Double parameter) {
        switch (type) {
            case COMMUNICATION:
                return parameter != null
                        ? new CommunicationSatelliteFactory(parameter)
                        : new CommunicationSatelliteFactory();
            case IMAGING:
                return parameter != null
                        ? new ImagingSatelliteFactory(parameter)
                        : new ImagingSatelliteFactory();
            default:
                throw new IllegalArgumentException("Unknown satellite type: " + type);
        }
    }
}