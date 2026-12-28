package ru.aston.hometask.task3;

public class Computer {
    private final String cpu;
    private final int ram;
    private final boolean hasGpu;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.hasGpu = builder.hasGpu;
    }

    @Override
    public String toString() {
        return "Computer{cpu='" + cpu + "', ram=" + ram + "GB, hasGpu=" + hasGpu + "}";
    }

    public static class Builder {
        private String cpu;
        private int ram;
        private boolean hasGpu;

        public Builder setCpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder setRam(int ram) {
            this.ram = ram;
            return this;
        }

        public Builder setHasGpu(boolean hasGpu) {
            this.hasGpu = hasGpu;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}