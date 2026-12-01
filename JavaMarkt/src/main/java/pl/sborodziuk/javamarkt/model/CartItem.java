package pl.sborodziuk.javamarkt.model;

public class CartItem implements Sellable {
    private final Product product;
    private double effectivePrice;

    public CartItem(Product product) {
        this.product = product;
        this.effectivePrice = product.getEffectivePrice();
    }

    @Override
    public String getCode() {
        return product.getCode();
    }

    @Override
    public String getName() {
        return product.getName();
    }

    @Override
    public double getEffectivePrice() {
        return effectivePrice;
    }

    public Product getProduct() {
        return product;
    }

    public double getBasePrice() {
        return product.getEffectivePrice();
    }

    public void setEffectivePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Effective price cannot be negative");
        }

        this.effectivePrice = price;
    }
}
