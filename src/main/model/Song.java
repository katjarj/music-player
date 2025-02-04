package model;

import java.io.IOException;

import org.farng.mp3.MP3File;
import org.farng.mp3.TagException;
import org.farng.mp3.id3.AbstractID3v2;

public class Song {

    private String title;
    private String artist;
    private String path;

    // construct song with given file path
    public Song(String path) throws IOException, TagException {
        this.path = path;
        MP3File mp3file = new MP3File(path);
        AbstractID3v2 tag = mp3file.getID3v2Tag();
        title = tag.getSongTitle();
        artist = tag.getLeadArtist();
    }

    // getters

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getPath() {
        return path;
    }

}
