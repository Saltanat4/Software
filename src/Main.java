public class Main {
    public static void main(String[] args) {
        Cake chocolateCake = new Cake.Builder()
                .setFlavor("Chocolate")
                .setLayers(3)
                .setHasFrosting(true)
                .build();

        System.out.println(chocolateCake);
    }
}
