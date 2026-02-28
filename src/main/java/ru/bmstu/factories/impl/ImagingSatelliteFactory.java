package ru.bmstu.factories.impl;

import ru.bmstu.ImagingSatellite;
import ru.bmstu.Satellite;
import ru.bmstu.constants.SatelliteConstants;
import ru.bmstu.factories.SatelliteFactory;

public class ImagingSatelliteFactory implements SatelliteFactory {

    private final double resolution;

    public ImagingSatelliteFactory() {
        this.resolution = SatelliteConstants.DEFAULT_IMAGING_RESOLUTION;
    }

    public ImagingSatelliteFactory(double resolution) {
        this.resolution = validateResolution(resolution);
    }

    @Override
    public Satellite createSatellite(String name, double batteryLevel) {
        return new ImagingSatellite(name, batteryLevel, resolution);
    }

    private double validateResolution(double resolution) {
        if (resolution < SatelliteConstants.MIN_RESOLUTION) {
            return SatelliteConstants.MIN_RESOLUTION;
        }
        if (resolution > SatelliteConstants.MAX_RESOLUTION) {
            return SatelliteConstants.MAX_RESOLUTION;
        }
        return resolution;
    }
}