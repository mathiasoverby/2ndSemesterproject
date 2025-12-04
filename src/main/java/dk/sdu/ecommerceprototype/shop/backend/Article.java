package dk.sdu.ecommerceprototype.shop.backend;

public class Article {
    private String title;
    private String text;
    private String media;

    public Article(String title, String text, String media) {
        this.title = title;
        this.text = text;
        this.media = media;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    public String getMedia() {
        return media;
    }
}
