package com.example.listcity;

/**
 * Represents a City with a city name and province.
 * This class implements Comparable so cities can be sorted alphabetically.
 */
public class City implements Comparable<City> {

    private String city;
    private String province;

    /**
     * Constructs a City object.
     *
     * @param city the name of the city
     * @param province the province the city belongs to
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return the city name
     */
    public String getCityName() {
        return city;
    }

    /**
     * Returns the province name.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares this city with another city alphabetically.
     *
     * @param other the other city to compare with
     * @return a negative number, zero, or positive number depending on alphabetical order
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.city);
    }

    /**
     * Checks whether two City objects are equal.
     * Two cities are equal if they have the same city name and province.
     *
     * @param o the object to compare with
     * @return true if both cities have the same name and province, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;

        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Generates a hash code for the city.
     * This is required when overriding equals().
     *
     * @return the hash code value
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}