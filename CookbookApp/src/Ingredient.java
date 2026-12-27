public class Ingredient {
    private int idIngredient;
    private String ingredientName;
    private int calories;

    public Ingredient(int idIngredient, String ingredientName, int calories) {
        this.idIngredient = idIngredient;
        this.ingredientName = ingredientName;
        this.calories = calories;
    }

    public int getIdIngredient() { return idIngredient; }
    public String getIngredientName() { return ingredientName; }
    public int getCalories() { return calories; }
}
