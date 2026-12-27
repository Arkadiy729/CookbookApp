public class RecipeIngredient {
    private int idPosition;
    private int idRecipe;
    private int idIngredient;
    private double quantity;
    private String unit;

    public RecipeIngredient(int idPosition, int idRecipe, int idIngredient, double quantity, String unit) {
        this.idPosition = idPosition;
        this.idRecipe = idRecipe;
        this.idIngredient = idIngredient;
        this.quantity = quantity;
        this.unit = unit;
    }

    public int getIdPosition() { return idPosition; }
    public int getIdRecipe() { return idRecipe; }
    public int getIdIngredient() { return idIngredient; }
    public double getQuantity() { return quantity; }
    public String getUnit() { return unit; }
}
