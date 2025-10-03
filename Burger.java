public class Burger extends Food {
    public Burger(ServingStyle servingStyle) {
        super(servingStyle);
    }

    @Override
    public void prepare() {
        System.out.println("Burger is " + servingStyle.serve());
    }
}

