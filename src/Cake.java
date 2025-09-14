public class Cake {
    private String flavor;
    private int layers;
    private boolean hasFrosting;

    private Cake(String flavor, int layers, boolean hasFrosting) {
        this.flavor = flavor;
        this.layers = layers;
        this.hasFrosting = hasFrosting;
    }

    public static class Builder {
        private String flavor;
        private int layers;
        private boolean hasFrosting;

        public Builder setFlavor(String flavor) {
            this.flavor = flavor;
            return this;
        }

        public Builder setLayers(int layers) {
            this.layers = layers;
            return this;
        }

        public Builder setHasFrosting(boolean hasFrosting) {
            this.hasFrosting = hasFrosting;
            return this;
        }

        public Cake build() {
            return new Cake(flavor, layers, hasFrosting);
        }
    }

    @Override
    public String toString() {
        return "Cake{" +
                "flavor='" + flavor + '\'' +
                ", layers=" + layers +
                ", hasFrosting=" + hasFrosting +
                '}';
    }
}
