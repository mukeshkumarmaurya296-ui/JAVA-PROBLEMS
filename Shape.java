class Shape {
    private static Shape instance;

    private Shape() {}

    public static Shape getInstance() {
        if (instance == null) {
            instance = new Shape();
        }
        return instance;
    }
}