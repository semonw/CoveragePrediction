package com.wireless.pathloss.param;

public enum EnvironmentType {
    // Hata/COST231 场景
    MEDIUM_CITY("中小城市"),
    LARGE_CITY("大城市"),
    SUBURBAN("郊区"),
    RURAL("农村"),

    // 3GPP 38.901 场景
    RMA("农村宏蜂窝"),
    UMA("城市宏蜂窝"),
    UMI("城市微蜂窝"),
    INH("室内热点");

    private final String description;

    EnvironmentType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
