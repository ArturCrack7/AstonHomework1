public final class User {
    private final String name;
    private final Address address;

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", address=" + address +
                '}';
    }

    public Address getAddress() {
        return (address != null)
                ? new Address(address.getCity(), address.getStreet())
                : null;
    }

    public String getName() {
        return name;
    }

    public User(String name, Address address) {
        this.name = name;
        this.address = (address != null)
                ? new Address(address.getCity(), address.getStreet())
                : null;
    }
}
