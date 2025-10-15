package com.example.listycity;

/**
 * Represents a city with a name and a province/state name.
 * Implements Comparable so that City objects can be sorted alphabetically by city name.
 */
public class City implements Comparable<City> {

    /**
     * The name of the city (e.g., "Edmonton").
     */
    private final String city;

    /**
     * The name of the province or state (e.g., "Alberta").
     */
    private final String province;

    /**
     * Constructs a new City.
     *
     * @param city     the city name (non-null)
     * @param province the province/state name (non-null)
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Returns the province or state name.
     *
     * @return the province/state name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city by city name in ascending lexicographical order.
     *
     * @param other the other city to compare to
     * @return a negative integer, zero, or a positive integer as this city name
     *         is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two City objects are considered equal if both city and province names are equal.
     *
     * @param obj the object to test for equality
     * @return true if equal by value; false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof City)) return false;
        City c = (City) obj;
        return this.city.equals(c.city) && this.province.equals(c.province);
    }

    /**
     * Hash code consistent with equals.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return (city + "#" + province).hashCode();
    }
}
