package model;

import java.io.IOException;

public class Song {

    private String path;

    // construct song with given file path
    public Song(String path) throws IOException {
        this.path = path;
    }

    // getters

    public String getPath() {
        return path;
    }

}
