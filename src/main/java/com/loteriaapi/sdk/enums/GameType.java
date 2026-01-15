package com.loteriaapi.sdk.enums;

/**
 * Available lottery game types
 */
public enum GameType {
    BONOLOTO("bonoloto"),
    EUROMILLONES("euromillones"),
    LOTOTURF("lototurf"),
    PRIMITIVA("primitiva"),
    GORDO("gordo"),
    QUINIELA("quiniela"),
    QUINIGOL("quinigol"),
    QUINTUPLE("quintuple"),
    NACIONAL("nacional"),
    EURODREAMS("eurodreams");

    private final String value;

    GameType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
