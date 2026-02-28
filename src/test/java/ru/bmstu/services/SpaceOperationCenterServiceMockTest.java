package ru.bmstu.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.bmstu.CommunicationSatellite;
import ru.bmstu.Satellite;
import ru.bmstu.SatelliteConstellation;
import ru.bmstu.repository.ConstellationRepository;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Мок-тесты SpaceOperationCenterService")
class SpaceOperationCenterServiceMockTest {

    private static final String CONSTELLATION_NAME = "Тест-группировка";
    private static final String COMMUNICATION_SATELLITE_NAME = "Тест-связь";
    private static final double TEST_BATTERY = 0.9;
    private static final double TEST_BANDWIDTH = 500.0;

    @Mock
    private ConstellationRepository repository;

    @Mock
    private SatelliteConstellation constellation;

    @InjectMocks
    private SpaceOperationCenterService service;

    private Satellite testSatellite;

    @BeforeEach
    void setUp() {
        testSatellite = new CommunicationSatellite(COMMUNICATION_SATELLITE_NAME, TEST_BATTERY, TEST_BANDWIDTH);
    }

    @Test
    @DisplayName("createAndSaveConstellation должен создавать и сохранять группировку")
    void createAndSaveConstellation_ShouldCreateAndSave() {
        // Act
        service.createAndSaveConstellation(CONSTELLATION_NAME);

        // Assert
        verify(repository, times(1)).addConstellation(any(SatelliteConstellation.class));
    }

    @Test
    @DisplayName("addSatelliteToConstellation должен добавлять спутник в группировку")
    void addSatelliteToConstellation_ShouldAddSatellite() {
        // Arrange
        when(repository.getConstellation(CONSTELLATION_NAME)).thenReturn(constellation);

        // Act
        service.addSatelliteToConstellation(CONSTELLATION_NAME, testSatellite);

        // Assert
        verify(repository, times(1)).getConstellation(CONSTELLATION_NAME);
        verify(constellation, times(1)).addSatellite(testSatellite);
    }

    @Test
    @DisplayName("executeConstellationMission должен выполнять миссии группировки")
    void executeConstellationMission_ShouldExecuteMissions() {
        // Arrange
        when(repository.getConstellation(CONSTELLATION_NAME)).thenReturn(constellation);

        // Act
        service.executeConstellationMission(CONSTELLATION_NAME);

        // Assert
        verify(repository, times(1)).getConstellation(CONSTELLATION_NAME);
        verify(constellation, times(1)).executeAllMissions();
    }

    @Test
    @DisplayName("activateAllSatellites должен активировать все спутники")
    void activateAllSatellites_ShouldActivateAllSatellites() {
        // Arrange
        when(repository.getConstellation(CONSTELLATION_NAME)).thenReturn(constellation);

        // Act
        service.activateAllSatellites(CONSTELLATION_NAME);

        // Assert
        verify(repository, times(1)).getConstellation(CONSTELLATION_NAME);
        verify(constellation, times(1)).getSatellites();
    }

    @Test
    @DisplayName("showConstellationStatus должен показывать статус группировки")
    void showConstellationStatus_ShouldShowStatus() {
        // Arrange
        when(repository.getConstellation(CONSTELLATION_NAME)).thenReturn(constellation);

        // Act
        service.showConstellationStatus(CONSTELLATION_NAME);

        // Assert
        verify(repository, times(1)).getConstellation(CONSTELLATION_NAME);
        verify(constellation, times(1)).getSatellites();
    }
}