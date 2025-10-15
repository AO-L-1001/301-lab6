package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CityList using JUnit 5 (Jupiter).
 */
class CityListTest {

    // ---------- Test helpers ----------

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    private CityList mockCityList() {
        CityList list = new CityList();
        list.add(mockCity());
        return list;
    }

    // ---------- Tests for add() ----------

    @Test
    void testAdd_addsCityAndIncreasesSize() {
        CityList list = mockCityList();
        assertEquals(1, list.countCities());

        City regina = new City("Regina", "Saskatchewan");
        list.add(regina);

        assertEquals(2, list.countCities());
        assertTrue(list.hasCity(regina));
    }

    @Test
    void testAdd_throwsWhenDuplicate() {
        CityList list = mockCityList();
        City duplicate = new City("Edmonton", "Alberta"); // equal by value

        assertThrows(IllegalArgumentException.class, () -> list.add(duplicate));
    }

    // ---------- Tests for getCities() (sorting) ----------

    @Test
    void testGetCities_returnsSortedCopy() {
        CityList list = new CityList();
        City edm = new City("Edmonton", "Alberta");
        City cha = new City("Charlottetown", "Prince Edward Island");
        list.add(edm);
        list.add(cha);

        // Sorted order: Charlottetown, Edmonton
        assertEquals("Charlottetown", list.getCities().get(0).getCityName());
        assertEquals("Edmonton",      list.getCities().get(1).getCityName());

        // Modifying returned list should NOT affect internal list
        list.getCities().clear();
        assertEquals(2, list.countCities());
    }

    // ---------- Tests for hasCity() ----------

    @Test
    void testHasCity_trueForExistingByValue() {
        CityList list = mockCityList();
        assertTrue(list.hasCity(new City("Edmonton", "Alberta"))); // equal by value
    }

    @Test
    void testHasCity_falseForMissing() {
        CityList list = mockCityList();
        assertFalse(list.hasCity(new City("Regina", "Saskatchewan")));
    }

    // ---------- Tests for delete() ----------

    @Test
    void testDelete_removesCity() {
        CityList list = new CityList();
        City regina = new City("Regina", "Saskatchewan");
        City edm = new City("Edmonton", "Alberta");
        list.add(regina);
        list.add(edm);

        list.delete(new City("Regina", "Saskatchewan")); // equal by value
        assertFalse(list.hasCity(regina));
        assertEquals(1, list.countCities());
    }

    @Test
    void testDelete_throwsWhenMissing() {
        CityList list = new CityList();
        assertThrows(IllegalArgumentException.class,
                () -> list.delete(new City("Calgary", "Alberta")));
    }

    // ---------- Tests for countCities() ----------

    @Test
    void testCountCities_countsCorrectly() {
        CityList list = new CityList();
        assertEquals(0, list.countCities());
        list.add(new City("Edmonton", "Alberta"));
        list.add(new City("Regina", "Saskatchewan"));
        assertEquals(2, list.countCities());
        list.delete(new City("Edmonton", "Alberta"));
        assertEquals(1, list.countCities());
    }
}
