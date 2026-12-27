import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    public MainWindow() {
        setTitle("Управление поваренной книгой");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 500);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        CategoryDAO categoryDAO = new CategoryDAO();
        CategoryTableModel categoryModel = new CategoryTableModel(categoryDAO.getAllCategories());
        JTable tableCategories = new JTable(categoryModel);
        tabbedPane.addTab("Категории", new JScrollPane(tableCategories));

        AuthorDAO authorDAO = new AuthorDAO();
        AuthorTableModel authorModel = new AuthorTableModel(authorDAO.getAllAuthors());
        JTable tableAuthors = new JTable(authorModel);
        tabbedPane.addTab("Авторы", new JScrollPane(tableAuthors));

        IngredientDAO ingredientDAO = new IngredientDAO();
        IngredientTableModel ingredientModel = new IngredientTableModel(ingredientDAO.getAllIngredients());
        JTable tableIngredients = new JTable(ingredientModel);
        tabbedPane.addTab("Ингредиенты", new JScrollPane(tableIngredients));

        RecipeDAO recipeDAO = new RecipeDAO();
        RecipeTableModel recipeModel = new RecipeTableModel(recipeDAO.getAllRecipes());
        JTable tableRecipes = new JTable(recipeModel);
        tabbedPane.addTab("Рецепты", new JScrollPane(tableRecipes));

        RecipeIngredientDAO riDAO = new RecipeIngredientDAO();
        RecipeIngredientTableModel riModel = new RecipeIngredientTableModel(riDAO.getAllRecipeIngredients());
        JTable tableRI = new JTable(riModel);
        tabbedPane.addTab("Состав рецепта", new JScrollPane(tableRI));

        add(tabbedPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainWindow().setVisible(true);
            }
        });
    }
}
