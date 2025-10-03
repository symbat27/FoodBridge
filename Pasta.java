public class Pasta extends Food {
    public Pasta (ServingStyle servingStyle) {
        super(servingStyle);
    }

    @Override
    public void prepare() {
        System.out.println("Pasta is " + servingStyle.serve());
    }
}
