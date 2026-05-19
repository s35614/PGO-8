public class Main {
    public static void main(String[] args) {
        // TASK 1
        UserValidator validator=new UserValidator();
        validator.addRule(form -> form.email().contains("@"));
        validator.addRule(form -> form.password().length()>=8);
        validator.addRule(form -> form.age()>=18);
        UserForm form=
                new UserForm(
                        "anna@example.com",
                        "bezpieczne123",
                        20
                );
        System.out.println(
                "User valid: "
                        + validator.isValid(form)
        );

        // TASK 2
        ServiceOrder order=
                new ServiceOrder(
                        "Firma Alfa",
                        10,
                        120
                );
        PriceCalculator calculator=
                new PriceCalculator();
        PriceStrategy standard=
                o->o.hours()*o.hourRate();
        PriceStrategy discount=
                o->o.hours()*o.hourRate()*0.90;
        PriceStrategy weekend=
                o->o.hours()*o.hourRate()*1.25;
        System.out.println(
                calculator.calculate(
                        order,
                        standard
                )
        );
        System.out.println(
                calculator.calculate(
                        order,
                        discount
                )
        );
        System.out.println(
                calculator.calculate(
                        order,
                        weekend
                )
        );

        // TASK 3
        Order shopOrder=
                new Order(
                        "ORD-100",
                        "Anna Kowalska"
                );
        shopOrder.addItem(
                new Order.OrderItem(
                        "Klawiatura",
                        249.99,
                        1
                )
        );
        shopOrder.addItem(
                new Order.OrderItem(
                        "Mysz",
                        99.99,
                        2
                )
        );
        OrderSummary summary=
                new OrderSummary(
                        shopOrder.getOrderNumber(),
                        shopOrder.getCustomerName(),
                        shopOrder.total()
                );
        System.out.println(summary);

        // TASK 4
        LibraryAccount account=
                new LibraryAccount(
                        "Jan Nowak",
                        3,
                        5
                );
        LibraryAccount.FineCalculator fineCalculator=
                account.new FineCalculator();
        double fine=
                fineCalculator.calculate();
        MessagePrinter printer=
                message ->
                        System.out.println(
                                "[BIBLIOTEKA] "
                                        + message
                        );
        printer.print(
                "Czytelnik: "
                        + account.getReaderName()
                        + ", oplata: "
                        + fine
                        + " zl"
        );
    }
}