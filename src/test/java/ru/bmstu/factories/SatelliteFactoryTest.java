package ru.bmstu.factories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.bmstu.CommunicationSatellite;
import ru.bmstu.ImagingSatellite;
import ru.bmstu.Satellite;
import ru.bmstu.constants.SatelliteConstants;
import ru.bmstu.factories.impl.CommunicationSatelliteFactory;
import ru.bmstu.factories.impl.ImagingSatelliteFactory;
import ru.bmstu.factories.impl.SatelliteFactoryProvider;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты фабрик спутников")
class SatelliteFactoryTest {

    private static final String SATELLITE_NAME = "Тест-спутник";
    private static final double TEST_BATTERY = 0.8;
    private static final double TEST_BANDWIDTH = 500.0;
    private static final double TEST_RESOLUTION = 2.5;

    @Test
    @DisplayName("CommunicationSatelliteFactory должен создавать спутники связи")
    void communicationFactory_ShouldCreateCommunicationSatellites() {
        // Arrange
        SatelliteFactory factory = new CommunicationSatelliteFactory(TEST_BANDWIDTH);

        // Act
        Satellite satellite = factory.createSatellite(SATELLITE_NAME, TEST_BATTERY);

        // Assert
        assertNotNull(satellite);
        assertTrue(satellite instanceof CommunicationSatellite);
        assertEquals(SATELLITE_NAME, satellite.getName());
        assertEquals(TEST_BATTERY, satellite.getEnergy().getBatteryLevel());
        assertEquals(TEST_BANDWIDTH, ((CommunicationSatellite) satellite).getBandwidth());
    }

    @Test
    @DisplayName("ImagingSatelliteFactory должен создавать спутники ДЗЗ")
    void imagingFactory_ShouldCreateImagingSatellites() {
        // Arrange
        SatelliteFactory factory = new ImagingSatelliteFactory(TEST_RESOLUTION);

        // Act
        Satellite satellite = factory.createSatellite(SATELLITE_NAME, TEST_BATTERY);

        // Assert
        assertNotNull(satellite);
        assertTrue(satellite instanceof ImagingSatellite);
        assertEquals(SATELLITE_NAME, satellite.getName());
        assertEquals(TEST_BATTERY, satellite.getEnergy().getBatteryLevel());
        assertEquals(TEST_RESOLUTION, ((ImagingSatellite) satellite).getResolution());
    }

    @Test
    @DisplayName("Фабрика с параметрами по умолчанию должна работать")
    void factoryWithDefaultParams_ShouldWork() {
        // Arrange
        SatelliteFactory commFactory = new CommunicationSatelliteFactory();
        SatelliteFactory imgFactory = new ImagingSatelliteFactory();

        // Act
        Satellite commSat = commFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);
        Satellite imgSat = imgFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);

        // Assert
        assertNotNull(commSat);
        assertNotNull(imgSat);
        assertEquals(SatelliteConstants.DEFAULT_COMMUNICATION_BANDWIDTH,
                ((CommunicationSatellite) commSat).getBandwidth());
        assertEquals(SatelliteConstants.DEFAULT_IMAGING_RESOLUTION,
                ((ImagingSatellite) imgSat).getResolution());
    }

    @Test
    @DisplayName("SatelliteFactoryProvider должен предоставлять правильные фабрики")
    void factoryProvider_ShouldProvideCorrectFactories() {
        // Act
        SatelliteFactory commFactory = SatelliteFactoryProvider.getFactory(
                SatelliteFactoryProvider.SatelliteType.COMMUNICATION, TEST_BANDWIDTH);
        SatelliteFactory imgFactory = SatelliteFactoryProvider.getFactory(
                SatelliteFactoryProvider.SatelliteType.IMAGING, TEST_RESOLUTION);

        // Assert
        assertTrue(commFactory instanceof CommunicationSatelliteFactory);
        assertTrue(imgFactory instanceof ImagingSatelliteFactory);

        Satellite commSat = commFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);
        Satellite imgSat = imgFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);

        assertTrue(commSat instanceof CommunicationSatellite);
        assertTrue(imgSat instanceof ImagingSatellite);
    }

    @Test
    @DisplayName("Фабрика должна корректно обрабатывать граничные значения")
    void factory_ShouldHandleBoundaryValues() {
        // Act
        SatelliteFactory commFactory = new CommunicationSatelliteFactory(SatelliteConstants.MAX_BANDWIDTH + 1000);
        SatelliteFactory imgFactory = new ImagingSatelliteFactory(SatelliteConstants.MAX_RESOLUTION + 10);

        Satellite commSat = commFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);
        Satellite imgSat = imgFactory.createSatellite(SATELLITE_NAME, TEST_BATTERY);

        // Assert
        assertEquals(SatelliteConstants.MAX_BANDWIDTH, ((CommunicationSatellite) commSat).getBandwidth());
        assertEquals(SatelliteConstants.MAX_RESOLUTION, ((ImagingSatellite) imgSat).getResolution());
    }
}