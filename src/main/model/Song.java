package model;

import java.io.IOException;
import java.io.File;

// a class representing a song with a file path, name, and artist
public class Song {

    private String path;
    private String title;
    private String artist;

    // construct song with given file path
    public Song(String path) throws IOException {
        // usage of File is to determine path validity
        File f = new File(path);
        if (f.isFile()) {
            this.path = path;
        } else {
            throw new IOException();
        }
    }

    // MODIFIES: this
    // EFFECTS: adds given title to this song;
    //          if title not given, provide default title
    public void setTitle(String title) {
        if (title.equals("")) {
            this.title = "Unknown Song";
        } else {
            this.title = title;
        }
    }

    // MODIFIES: this
    // EFFECTS: adds given artist to this song;
    //          if artist not given, provide default artist
    public void setArtist(String artist) {
        if (artist.equals("")) {
            this.artist = "Unknown Artist";
        } else {
            this.artist = artist;
        }
    }

    // getters

    public String getPath() {
        return path;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }
}
