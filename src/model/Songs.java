package model;

public class Songs {
    private String songId;
    private String title;
    private String artist;
    private String genre;

    public Songs(String songId,String title, String artist, String genre) {
        this.songId=songId;
        this.title = title;
        this.artist = artist;
        this.genre = genre;
    }

    public String getSongId() {
        return songId;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public void setSongId(String songId) {
        this.songId = songId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
