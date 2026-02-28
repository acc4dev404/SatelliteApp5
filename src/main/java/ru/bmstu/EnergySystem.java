package ru.bmstu;

import lombok.Getter;
import lombok.ToString;
import ru.bmstu.constants.EnergySystemConstants;

@Getter
@ToString
public class EnergySystem {
    private double batteryLevel;

    private EnergySystem(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public boolean consume(double amount) {
        if (amount <= 0 || batteryLevel <= EnergySystemConstants.MIN_BATTERY) {
            return false;
        }
        batteryLevel = Math.max(EnergySystemConstants.MIN_BATTERY, batteryLevel - amount);
        return true;
    }

    public boolean hasSufficientPower() {
        return batteryLevel > EnergySystemConstants.LOW_BATTERY_THRESHOLD;
    }

    public static EnergySystemBuilder builder() {
        return new EnergySystemBuilder();
    }

    public static class EnergySystemBuilder {
        private double batteryLevel = EnergySystemConstants.DEFAULT_BATTERY_LEVEL;

        public EnergySystemBuilder batteryLevel(double batteryLevel) {
            this.batteryLevel = Math.max(EnergySystemConstants.MIN_BATTERY,
                    Math.min(EnergySystemConstants.MAX_BATTERY, batteryLevel));
            return this;
        }

        public EnergySystem build() {
            return new EnergySystem(batteryLevel);
        }
    }
}