import javax.swing.table.AbstractTableModel;
import java.util.List;

public class AuthorTableModel extends AbstractTableModel {
    private List<Author> list;
    private String[] columnNames = {"ID Автора", "ФИО автора", "Страна кухни", "Специализация"};

    public AuthorTableModel(List<Author> list) { this.list = list; }
    public int getRowCount() { return list.size(); }
    public int getColumnCount() { return columnNames.length; }
    public String getColumnName(int col) { return columnNames[col]; }
    public Object getValueAt(int row, int col) {
        Author a = list.get(row);
        if (col == 0) return a.getIdAuthor();
        if (col == 1) return a.getFullName();
        if (col == 2) return a.getCuisineCountry();
        if (col == 3) return a.getSpecialization();
        return null;
    }
}
