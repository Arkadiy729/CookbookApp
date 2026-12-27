import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeDAO {
    public List<Recipe> getAllRecipes() {
        List<Recipe> list = new ArrayList<>();
        String sql = "SELECT id_recipe, id_category, id_author, dish_name, cooking_time, cooking_description FROM recipes";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Recipe(
                    rs.getInt("id_recipe"),
                    "Категория ID: " + rs.getInt("id_category"),
                    "Автор ID: " + rs.getInt("id_author"),
                    rs.getString("dish_name"),
                    rs.getInt("cooking_time"),
                    rs.getString("cooking_description")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
