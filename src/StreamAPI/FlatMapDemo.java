package StreamAPI;

import java.util.List;
import java.util.stream.Collectors;

public class FlatMapDemo {
    public static void main(String[] args){
        List<Customer> customers = List.of(
                new Customer("Hari",List.of("1111","2222")),
                new Customer("Raj",List.of("3333","4444")),
                new Customer("Monica",List.of("5555","6666")),
                new Customer("Ashish",List.of("7777","8888"))
        );
        List<String> phones = customers.stream()
                .flatMap(customer -> customer.PhoneNo().stream())
                .collect(Collectors.toList());

        phones.forEach(System.out::println);
    }
}
