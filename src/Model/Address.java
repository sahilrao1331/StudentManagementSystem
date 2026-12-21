package Model;

import java.util.ArrayList;

public final class Address implements Cloneable {
    private final String city;
    private final int pincode;
    private final ArrayList<String> landmark;

    public Address(String city, int pincode, ArrayList<String> landmark) {
        this.city = city;
        this.pincode = pincode;
        this.landmark = new ArrayList<>(landmark);
    }
    public Address(Address address) {
        this.city = address.city;
        this.pincode = address.pincode;
        this.landmark = new ArrayList<>(address.landmark);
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

    public Address clone() {
            try {
                return (Address) super.clone();
                // Address copy = new Address(this);  this is deep copy and clone by default performs shallow copy
                // return copy;
            }
            catch (CloneNotSupportedException e) {
                System.out.println(e);
                return null;
            }
    }
}
