import java.math.BigDecimal;
import java.util.Objects;

public class LineItem {
    private final Product product;
    private int quantity;

    public LineItem(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public BigDecimal getTotal(){
        return product.getUnitPrice().multiply(BigDecimal.valueOf(quantity)).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    public String toString() {
        return String.format("%s    %d @ %s  = %s", product.getName(), quantity, product.getUnitPrice().toPlainString(), getTotal().toPlainString());
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LineItem lineItem = (LineItem) o;
        return quantity == lineItem.quantity && product.equals(lineItem.product);
    }

    public int hashCode(){
        return Objects.hash(product, quantity);
    }
}
