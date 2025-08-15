package ru.netology.radio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    // --- конструкторы ---
    @Test
    @DisplayName("По умолчанию 10 станций и станция 0")
    void defaultConstructor() {
        Radio radio = new Radio();
        assertEquals(10, radio.getStationCount());
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    @DisplayName("Параметризованный конструктор задаёт количество станций")
    void customStationCount() {
        Radio radio = new Radio(30);
        assertEquals(30, radio.getStationCount());
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    @DisplayName("Некорректное количество станций -> дефолт 10")
    void invalidStationCountFallsBackToDefault() {
        assertEquals(10, new Radio(0).getStationCount());
        assertEquals(10, new Radio(-5).getStationCount());
    }

    // --- сеттер станции и границы ---
    @Test
    @DisplayName("setCurrentStation принимает границы и середину")
    void setCurrentStationInRange() {
        Radio radio = new Radio(5); // 0..4
        radio.setCurrentStation(0);
        assertEquals(0, radio.getCurrentStation());
        radio.setCurrentStation(4);
        assertEquals(4, radio.getCurrentStation());
        radio.setCurrentStation(2);
        assertEquals(2, radio.getCurrentStation());
    }

    @Test
    @DisplayName("setCurrentStation игнорирует вне диапазона")
    void setCurrentStationOutOfRangeIgnored() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        radio.setCurrentStation(-1);
        assertEquals(3, radio.getCurrentStation());
        radio.setCurrentStation(5);
        assertEquals(3, radio.getCurrentStation());
    }

    // --- next / prev ---
    @Test
    @DisplayName("next: обычное увеличение")
    void nextIncrements() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(7);
        radio.next();
        assertEquals(8, radio.getCurrentStation());
    }

    @Test
    @DisplayName("next: с максимальной на 0")
    void nextWrapsToZero() {
        Radio radio = new Radio(3); // 0..2
        radio.setCurrentStation(2);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    @DisplayName("prev: обычное уменьшение")
    void prevDecrements() {
        Radio radio = new Radio(10);
        radio.setCurrentStation(5);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    @DisplayName("prev: с 0 на максимальную")
    void prevWrapsToMax() {
        Radio radio = new Radio(3); // макс 2
        radio.setCurrentStation(0);
        radio.prev();
        assertEquals(2, radio.getCurrentStation());
    }

    // --- громкость ---
    @Test
    @DisplayName("setCurrentVolume в пределах 0..100")
    void setVolumeInRange() {
        Radio radio = new Radio();
        radio.setCurrentVolume(0);
        assertEquals(0, radio.getCurrentVolume());
        radio.setCurrentVolume(100);
        assertEquals(100, radio.getCurrentVolume());
        radio.setCurrentVolume(50);
        assertEquals(50, radio.getCurrentVolume());
    }

    @Test
    @DisplayName("setCurrentVolume вне диапазона игнорируется")
    void setVolumeOutOfRangeIgnored() {
        Radio radio = new Radio();
        radio.setCurrentVolume(25);
        radio.setCurrentVolume(-1);
        assertEquals(25, radio.getCurrentVolume());
        radio.setCurrentVolume(101);
        assertEquals(25, radio.getCurrentVolume());
    }

    @Test
    @DisplayName("increaseVolume не превышает 100")
    void increaseClampedAtMax() {
        Radio radio = new Radio();
        radio.setCurrentVolume(100);
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    @DisplayName("decreaseVolume не опускается ниже 0")
    void decreaseClampedAtMin() {
        Radio radio = new Radio();
        radio.setCurrentVolume(0);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    @DisplayName("Обычные изменения громкости")
    void volumeChangesNormally() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);
        radio.increaseVolume(); // 51
        radio.increaseVolume(); // 52
        radio.decreaseVolume(); // 51
        assertEquals(51, radio.getCurrentVolume());
    }
}
