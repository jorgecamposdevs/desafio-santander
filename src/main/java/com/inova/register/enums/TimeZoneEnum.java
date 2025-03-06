package com.inova.register.enums;

import lombok.Getter;

@Getter
public enum TimeZoneEnum {

    AMERICA_SAO_PAULO("America/Sao_Paulo", "dd/MM/yyyy - HH:mm");

    private final String zoneId;
    private final String patterns;

    TimeZoneEnum(String zoneId, String patterns) {
        this.zoneId = zoneId;
        this.patterns = patterns;
    }
}
