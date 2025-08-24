package org.fango;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParcelServiceTest {
    double baseCost = App.LocalCost;

    @BeforeEach
    void setUp() {
        baseCost = App.LocalCost;
    }

    @Test
    void calculateCostLocal() {
        int weight = 4;
        Parcel parcel = new Parcel(weight, 1); // zone locale
        double cost = ParcelService.calculateCost(parcel);
        assertEquals(App.LocalCost * weight, cost);
    }

    @Test
    void calculateCostNational() {
        int weight = 3;
        Parcel parcel = new Parcel(weight, 2); // zone nationale
        double cost = ParcelService.calculateCost(parcel);
        assertEquals(App.NationalCost * weight, cost);
    }

    @Test
    void calculateCostInternational() {
        int weight = 2;
        Parcel parcel = new Parcel(weight,3); // zone internationale
        double cost = ParcelService.calculateCost(parcel);
        assertEquals(App.InternationalCost * weight, cost);
    }

    @Test
    void calculateCostInvalidZone() {
        int weight = 5;
        Parcel parcel = new Parcel(weight, 99); // zone invalide
        double cost = ParcelService.calculateCost(parcel);
        assertEquals(0, cost);
    }
}