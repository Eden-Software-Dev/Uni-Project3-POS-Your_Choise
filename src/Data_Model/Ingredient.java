package Data_Model;

/**
 *
 * @author SHANGZ
 */
public class Ingredient {
    private String ingredientId;
    private String tableId;
    private String ingredientName;
    private String price;
    private String wPrice;
    private String units;
    private String wUnits;
    private boolean isUpdated = false;

    public String getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(String ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getIngredientName() {
        return ingredientName;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getUnits() {
        return units;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public String getwUnits() {
        return wUnits;
    }

    public void setwUnits(String wUnits) {
        this.wUnits = wUnits;
    }

    public String getwPrice() {
        return wPrice;
    }

    public void setwPrice(String wPrice) {
        this.wPrice = wPrice;
    }

    public boolean isUpdated() {
        return isUpdated;
    }
    
    public void setIsUpdated(boolean condition) {
        this.isUpdated = condition;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String stockId) {
        this.tableId = stockId;
    }
}
