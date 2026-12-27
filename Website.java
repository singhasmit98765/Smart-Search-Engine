
public class Website {
    String title;
    String url;
    String description;
    String category;
    String keywords;
    int popularity;
    int score;

    public Website(String title, String url, String description, String category, String keywords, int popularity) {
        this.title = title;
        this.url = url;
        this.description = description;
        this.category = category;
        this.keywords = keywords.toLowerCase();
        this.popularity = popularity;
        this.score = 0;
    }
}
