public class Author {
    private int idAuthor;
    private String fullName;
    private String cuisineCountry;
    private String specialization;

    public Author(int idAuthor, String fullName, String cuisineCountry, String specialization) {
        this.idAuthor = idAuthor;
        this.fullName = fullName;
        this.cuisineCountry = cuisineCountry;
        this.specialization = specialization;
    }

    public int getIdAuthor() { return idAuthor; }
    public String getFullName() { return fullName; }
    public String getCuisineCountry() { return cuisineCountry; }
    public String getSpecialization() { return specialization; }
}
