package ru.bmstu;

public abstract class Satellite {

    protected String name;
    protected SatelliteState state;
    protected EnergySystem energy;

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.energy = EnergySystem.builder()
                .batteryLevel(batteryLevel)
                .build();
        this.state = new SatelliteState();
        System.out.println("Создан спутник: " + name + " (" + energy.getBatteryLevel() + ")");
    }

    public String getName() {
        return name;
    }

    public SatelliteState getState() {
        return state;
    }

    public EnergySystem getEnergy() {
        return energy;
    }

    public boolean activate() {
        if (state.activate(energy.hasSufficientPower())) {
            System.out.println("✅ " + name + ": Активация успешна");
            return true;
        }
        System.out.println("\uD83D\uDED1 " + name + ": Ошибка активации (заряд: " + (int)(getEnergy().getBatteryLevel() * 100) + "%)");
        return false;
    }

    public void deactivate() {
        if (state.isActive()) {
            state.deactivate();
            System.out.println("\uD83D\uDED1 " + name + ": Деактивирован");
        }
    }

    public abstract void performMission();
}