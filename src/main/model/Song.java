package model;

public class Song {

    private String title;
    private String artist;
    private String length;
    private String path;

    // construct song with given file path
    public Song(String path) {
        this.path = path;
        // other variables will be taken by reading data from MP3
    }

    // getters

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getLength() {
        return length;
    }

    public String getPath() {
        return path;
    }

}
