package ru.bmstu.factories.impl;

import ru.bmstu.CommunicationSatellite;
import ru.bmstu.Satellite;
import ru.bmstu.constants.SatelliteConstants;
import ru.bmstu.factories.SatelliteFactory;

public class CommunicationSatelliteFactory implements SatelliteFactory {

    private final double bandwidth;

    public CommunicationSatelliteFactory() {
        this.bandwidth = SatelliteConstants.DEFAULT_COMMUNICATION_BANDWIDTH;
    }

    public CommunicationSatelliteFactory(double bandwidth) {
        this.bandwidth = validateBandwidth(bandwidth);
    }

    @Override
    public Satellite createSatellite(String name, double batteryLevel) {
        return new CommunicationSatellite(name, batteryLevel, bandwidth);
    }

    private double validateBandwidth(double bandwidth) {
        if (bandwidth < SatelliteConstants.MIN_BANDWIDTH) {
            return SatelliteConstants.MIN_BANDWIDTH;
        }
        if (bandwidth > SatelliteConstants.MAX_BANDWIDTH) {
            return SatelliteConstants.MAX_BANDWIDTH;
        }
        return bandwidth;
    }
}