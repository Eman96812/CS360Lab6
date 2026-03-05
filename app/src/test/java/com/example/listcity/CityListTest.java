package com.example.listcity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.example.listcity.City;
import com.example.listcity.CityList;

class CityListTest {

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    private CityList mockCityList() {
        CityList list = new CityList();
        list.add(mockCity());
        return list;
    }

    // ---- Existing handout-style tests (add + exception + sorting) ----

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> cityList.add(city));
    }

    @Test
    void testGetCitiesSorted() {
        CityList cityList = mockCityList();

        // Edmonton is currently first
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // Charlottetown should come before Edmonton alphabetically
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    // ---- LAB 6 REQUIRED METHODS: hasCity, delete, countCities ----

    @Test
    void testHasCityTrue() {
        CityList cityList = mockCityList();
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
    }

    @Test
    void testHasCityFalse() {
        CityList cityList = mockCityList();
        assertFalse(cityList.hasCity(new City("Calgary", "Alberta")));
    }

    @Test
    void testDeleteRemovesCity() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        City edmonton = new City("Edmonton", "Alberta");
        cityList.delete(edmonton);

        assertEquals(0, cityList.countCities());
        assertFalse(cityList.hasCity(edmonton));
    }

    @Test
    void testDeleteThrowsWhenMissing() {
        CityList cityList = mockCityList();

        City missing = new City("Toronto", "Ontario");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(missing));
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.countCities());

        cityList.add(new City("Regina", "Saskatchewan"));
        cityList.add(new City("Toronto", "Ontario"));

        assertEquals(3, cityList.countCities());
    }
}