public class Recipe {
    private int idRecipe;
    private String categoryInfo;
    private String authorInfo;
    private String dishName;
    private int cookingTime;
    private String cookingDescription;

    public Recipe(int idRecipe, String categoryInfo, String authorInfo, String dishName, int cookingTime, String cookingDescription) {
        this.idRecipe = idRecipe;
        this.categoryInfo = categoryInfo;
        this.authorInfo = authorInfo;
        this.dishName = dishName;
        this.cookingTime = cookingTime;
        this.cookingDescription = cookingDescription;
    }

    public int getIdRecipe() { return idRecipe; }
    public String getCategoryInfo() { return categoryInfo; }
    public String getAuthorInfo() { return authorInfo; }
    public String getDishName() { return dishName; }
    public int getCookingTime() { return cookingTime; }
    public String getCookingDescription() { return cookingDescription; }
}
