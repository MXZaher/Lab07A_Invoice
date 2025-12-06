import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private final String name;
    private final BigDecimal unitPrice;

    public Product(String name, BigDecimal unitPrice){
        this.name = name.trim();
        this.unitPrice = unitPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    public String getName(){
        return name;
    }

    public BigDecimal getUnitPrice(){
        return unitPrice;
    }

    public String toString(){
        return name + " (" + unitPrice.toString() + ")";
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return name.equals(product.name) && unitPrice.equals(product.unitPrice);
    }
    public int hashCode(){
        return Objects.hash(name, unitPrice);
    }
}
