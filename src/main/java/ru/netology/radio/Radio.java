package ru.netology.radio;

public class Radio {
    public static final int MIN_VOLUME = 0;
    public static final int MAX_VOLUME = 100;

    // Кол-во станций задаётся конструктором (по умолчанию 10)
    private final int stationCount;

    // Текущее состояние
    private int currentStation; // 0..stationCount-1
    private int currentVolume;  // 0..100

    public Radio() {
        this(10);
    }

    public Radio(int stationCount) {
        if (stationCount < 1) {
            stationCount = 10; // безопасный дефолт
        }
        this.stationCount = stationCount;
        this.currentStation = 0;
        this.currentVolume = 0;
    }

    public int getStationCount() {
        return stationCount;
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public void setCurrentStation(int station) {
        if (station >= 0 && station < stationCount) {
            this.currentStation = station;
        }
    }

    public void next() {
        if (currentStation >= stationCount - 1) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prev() {
        if (currentStation <= 0) {
            currentStation = stationCount - 1;
        } else {
            currentStation--;
        }
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(int volume) {
        if (volume >= MIN_VOLUME && volume <= MAX_VOLUME) {
            this.currentVolume = volume;
        }
    }

    public void increaseVolume() {
        if (currentVolume < MAX_VOLUME) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > MIN_VOLUME) {
            currentVolume--;
        }
    }
}