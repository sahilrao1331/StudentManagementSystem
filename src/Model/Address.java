package Model;

import java.util.ArrayList;

public final class Address {
    private final String city;
    private final int pincode;
    private final ArrayList<String> landmark;

    public Address(String city, int pincode, ArrayList<String> landmark) {
        this.city = city;
        this.pincode = pincode;
        this.landmark = new ArrayList<>(landmark);
    }
    public String getCity() {
        return city;
    }
    public int getPincode() {
        return pincode;
    }
    public ArrayList<String> getLandmark() {
        return new ArrayList<>(landmark);
    }
}
