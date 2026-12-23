import java.util.Objects;

public class Address {
    String country;
    String city;

    public Address(String country, String city){
        this.country = country;
        this.city = city;
    }

    @Override
    public int hashCode() {
        return Objects.hash(country, city);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(!(obj instanceof Address address)){
            return false;
        }
        return Objects.equals(country, address.country) && Objects.equals(city, address.city);
    }
}
