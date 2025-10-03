public class Pizza extends Food {
    public Pizza(ServingStyle servingStyle) {
        super(servingStyle);
    }

    @Override
    public void prepare() {
        System.out.println("Pizza is " + servingStyle.serve());
    }
}

