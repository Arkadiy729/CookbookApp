import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeIngredientDAO {
    public List<RecipeIngredient> getAllRecipeIngredients() {
        List<RecipeIngredient> list = new ArrayList<>();
        String sql = "SELECT id_position, id_recipe, id_ingredient, quantity, unit FROM recipe_ingredients";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new RecipeIngredient(
                    rs.getInt("id_position"),
                    rs.getInt("id_recipe"),
                    rs.getInt("id_ingredient"),
                    rs.getDouble("quantity"),
                    rs.getString("unit")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
