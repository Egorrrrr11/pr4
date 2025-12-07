package ru.mirea.egor.pr4.seasons;

public enum Season {
    WINTER(-10) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    },
    SPRING(10) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    },
    SUMMER(25) {
        @Override
        public String getDescription() {
            return "Теплое время года";
        }
    },
    AUTUMN(15) {
        @Override
        public String getDescription() {
            return "Холодное время года";
        }
    };

    private final int averageTemperature;

    Season(int averageTemperature) {
        this.averageTemperature = averageTemperature;
    }

    public int getAverageTemperature() {
        return averageTemperature;
    }

    public abstract String getDescription(); // Абстрактный метод, который должен быть реализован каждым элементом

    @Override
    public String toString() {
        return name() + " (средняя температура: " + averageTemperature + "°C, " + getDescription() + ")";
    }
}