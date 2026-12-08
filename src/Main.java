//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Address address = new Address("Уфа", "ул. Ленина");
        User user = new User("Артур", address);
        System.out.println("До изменений: " + user);
        address.setCity("Москва");
        user.getAddress().setStreet("ул. Тверская");
        System.out.println("После попыток изменения: " + user);
    }
}