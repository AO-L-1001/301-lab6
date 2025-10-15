package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains a list of City objects. Provides methods to add, query, delete, count,
 * and retrieve cities in sorted order.
 */
public class CityList {

    /**
     * Internal storage of cities.
     */
    private final List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * <p>Equality is defined by {@link City#equals(Object)}; i.e., city name and province
     * must both match for two City objects to be considered the same.</p>
     *
     * @param city the city to add
     * @throws IllegalArgumentException if the city already exists in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists in the list.");
        }
        cities.add(city);
    }

    /**
     * Returns a new list of cities sorted by city name in ascending order.
     * The returned list is a defensive copy; modifying it will not affect the internal list.
     *
     * @return a sorted copy of the city list
     */
    public List<City> getCities() {
        List<City> copy = new ArrayList<>(cities);
        Collections.sort(copy);
        return copy;
    }

    /**
     * Returns whether the given city exists in the list.
     *
     * @param city the city to check
     * @return true if present; false otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes the given city from the list if it exists; otherwise throws an exception.
     *
     * @param city the city to delete
     * @throws IllegalArgumentException if the city is not present in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in the list.");
        }
        cities.remove(city);
    }

    /**
     * Returns how many cities are currently in the list.
     *
     * @return the number of cities
     */
    public int countCities() {
        return cities.size();
    }
}
