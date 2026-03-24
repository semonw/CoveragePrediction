package com.wireless.pathloss.param;

import java.util.Objects;

/**
 * 传播参数封装类
 */
public class PropagationParameters {

    /** 频率 (MHz) */
    private final double frequency;

    /** 发射机与接收机距离 (km) */
    private final double distance;

    /** 基站天线高度 (m) */
    private final double bsHeight;

    /** 移动台天线高度 (m) */
    private final double msHeight;

    /** 环境类型 */
    private final EnvironmentType environment;

    /** 是否视距传播 (LOS) - 用于3GPP模型 */
    private final boolean los;

    /** 建筑高度 (m) - 用于某些模型 */
    private final double buildingHeight;

    private PropagationParameters(Builder builder) {
        this.frequency = builder.frequency;
        this.distance = builder.distance;
        this.bsHeight = builder.bsHeight;
        this.msHeight = builder.msHeight;
        this.environment = builder.environment;
        this.los = builder.los;
        this.buildingHeight = builder.buildingHeight;
    }

    // Getters
    public double getFrequency() { return frequency; }
    public double getDistance() { return distance; }
    public double getBsHeight() { return bsHeight; }
    public double getMsHeight() { return msHeight; }
    public EnvironmentType getEnvironment() { return environment; }
    public boolean isLos() { return los; }
    public double getBuildingHeight() { return buildingHeight; }

    /**
     * 参数校验
     */
    public void validate() {
        if (frequency <= 0) {
            throw new IllegalArgumentException("频率必须大于0");
        }
        if (distance <= 0) {
            throw new IllegalArgumentException("距离必须大于0");
        }
        if (bsHeight <= 0 || msHeight <= 0) {
            throw new IllegalArgumentException("天线高度必须大于0");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private double frequency = 1800;      // 默认1800MHz
        private double distance = 1.0;        // 默认1km
        private double bsHeight = 30;         // 默认30m
        private double msHeight = 1.5;        // 默认1.5m
        private EnvironmentType environment = EnvironmentType.MEDIUM_CITY;
        private boolean los = false;
        private double buildingHeight = 20;

        public Builder frequency(double frequency) {
            this.frequency = frequency;
            return this;
        }

        public Builder distance(double distance) {
            this.distance = distance;
            return this;
        }

        public Builder bsHeight(double bsHeight) {
            this.bsHeight = bsHeight;
            return this;
        }

        public Builder msHeight(double msHeight) {
            this.msHeight = msHeight;
            return this;
        }

        public Builder environment(EnvironmentType environment) {
            this.environment = environment;
            return this;
        }

        public Builder los(boolean los) {
            this.los = los;
            return this;
        }

        public Builder buildingHeight(double buildingHeight) {
            this.buildingHeight = buildingHeight;
            return this;
        }

        public PropagationParameters build() {
            return new PropagationParameters(this);
        }
    }
}
