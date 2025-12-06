import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Invoice {
    private final List<LineItem> items = new ArrayList<>();

    public Invoice(){}

    public void addLineItem(LineItem item){
        items.add(item);
    }
    public List<LineItem> getLineItems(){
        return Collections.unmodifiableList(items);
    }
    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.valueOf(0);
        for (LineItem li : items){
            total = total.add(li.getTotal());
        }
        return total.setScale(2, BigDecimal.ROUND_HALF_UP);
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Invoice:\n");
        for (int i = 0; i < items.size(); i++){
            sb.append(String.format("%2d. %s\n", i + 1, items.get(i).toString()));
        }
        sb.append("\n");
        sb.append("Total: ").append(getTotal().toPlainString()).append("\n");
        return sb.toString();
    }
    public void clear(){
        items.clear();
    }
}
