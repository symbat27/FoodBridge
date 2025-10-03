public abstract class Food {
    protected ServingStyle servingStyle;

    public Food(ServingStyle servingStyle) {
        this.servingStyle = servingStyle;
    }

    public abstract void prepare();
}

