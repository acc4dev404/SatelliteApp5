package ru.bmstu;

import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@ToString
public class SatelliteConstellation {
    private final String constellationName;
    private final List<Satellite> satellites;

    public SatelliteConstellation(String constellationName) {
        this.constellationName = constellationName;
        this.satellites = new ArrayList<>();
        System.out.println("Создана спутниковая группировка: " + constellationName);
    }

    private SatelliteConstellation(String constellationName, List<Satellite> satellites) {
        this.constellationName = constellationName;
        this.satellites = new ArrayList<>(satellites);
        System.out.println("Создана спутниковая группировка: " + constellationName +
                " с " + satellites.size() + " спутниками");
    }

    public void addSatellite(Satellite satellite) {
        if (satellite != null && !satellites.contains(satellite)) {
            satellites.add(satellite);
            System.out.println(satellite.getName() + " добавлен в группировку '" + constellationName + "'");
        }
    }

    public void executeAllMissions() {
        System.out.println("ВЫПОЛНЕНИЕ МИССИЙ ГРУППИРОВКИ " + constellationName.toUpperCase());
        System.out.println("=".repeat(50));

        for (Satellite satellite : satellites) {
            satellite.performMission();
        }
    }

    public static ConstellationBuilder builder(String constellationName) {
        return new ConstellationBuilder(constellationName);
    }

    public static class ConstellationBuilder {
        private final String constellationName;
        private final List<Satellite> satellites = new ArrayList<>();

        private ConstellationBuilder(String constellationName) {
            this.constellationName = constellationName;
        }

        public ConstellationBuilder addSatellite(Satellite satellite) {
            this.satellites.add(satellite);
            return this;
        }

        public ConstellationBuilder addSatellites(List<Satellite> satellites) {
            this.satellites.addAll(satellites);
            return this;
        }

        public SatelliteConstellation build() {
            if (satellites.isEmpty()) {
                return new SatelliteConstellation(constellationName);
            }
            return new SatelliteConstellation(constellationName, satellites);
        }
    }
}