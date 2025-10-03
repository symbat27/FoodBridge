public class Main {
    public static void main(String[] args) {
        Food pizzaDelivery = new Pizza(new Delivery());
        Food burgerTakeAway = new Burger(new TakeAway());
        Food pastaDineIn = new Pasta(new DineIn());

        pizzaDelivery.prepare();
        burgerTakeAway.prepare();
        pastaDineIn.prepare();
    }
}

