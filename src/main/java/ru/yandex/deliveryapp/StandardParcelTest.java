package main.java.ru.yandex.deliveryapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StandardParcelTest {

    @Test
    void calculateDeliveryCost() {
        StandardParcel parcel = new StandardParcel("q", 2, "w", 1);
        assertEquals(4, parcel.calculateDeliveryCost());
    }
}