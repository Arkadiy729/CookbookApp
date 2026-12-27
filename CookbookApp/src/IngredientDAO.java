import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IngredientDAO {
    public List<Ingredient> getAllIngredients() {
        List<Ingredient> list = new ArrayList<>();
        String sql = "SELECT id_ingredient, ingredient_name, calories FROM ingredients";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Ingredient(
                    rs.getInt("id_ingredient"),
                    rs.getString("ingredient_name"),
                    rs.getInt("calories")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
