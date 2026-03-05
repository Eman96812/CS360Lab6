package com.example.listcity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps track of a list of city objects
 **/
public class CityList {

    /**
     * Internal storage for city objects.
     */
    private final List<com.example.listcity.City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * @param city candidate city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(com.example.listcity.City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns whether a given city is present in the list.
     *
     * @param city the city to search for
     * @return true if the list contains the given city; false otherwise
     */
    public boolean hasCity(com.example.listcity.City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a city from the list if it exists.
     *
     * @param city the city to delete
     * @throws IllegalArgumentException if the city does not exist in the list
     */
    public void delete(com.example.listcity.City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in the list.
     *
     * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Returns a sorted list of cities by city name.
     * <p>
     * This returns a NEW list so callers cannot accidentally modify internal storage.
     * </p>
     *
     * @return a sorted copy of the city list
     */
    public List<com.example.listcity.City> getCities() {
        List<com.example.listcity.City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }
}