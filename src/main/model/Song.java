package model;

import java.io.IOException;

import org.farng.mp3.MP3File;
import org.farng.mp3.TagException;
import org.farng.mp3.id3.AbstractID3v2;
import org.farng.mp3.id3.AbstractID3v1;

public class Song {

    private String title;
    private String artist;
    private String path;

    // construct song with given file path
    public Song(String path) throws IOException, TagException {
        this.path = path;
        MP3File mp3file = new MP3File(path);

        if (mp3file.hasID3v1Tag()) {
            setID3v1Tag(mp3file);
        } else if (mp3file.hasID3v2Tag()) {
            setID3v2Tag(mp3file);
        } else {
            setGenericTitle();
        }
    }

    // MODIFIES: this
    // EFFECTS: sets title/artist based on ID3v1 tag
    public void setID3v1Tag(MP3File mp3File) {
        AbstractID3v1 tag = mp3File.getID3v1Tag();
        title = tag.getSongTitle();
        artist = tag.getLeadArtist();
    }

    // MODIFIES: this
    // EFFECTS: sets title/artist based on ID3v2 tag
    public void setID3v2Tag(MP3File mp3File) {
        AbstractID3v2 tag = mp3File.getID3v2Tag();
        title = tag.getSongTitle();
        artist = tag.getLeadArtist();
    }

    // MODIFIES: this
    // EFFECTS: sets path name as title and no artist since metadata is not present
    public void setGenericTitle() {
        title = path;
        artist = "";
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
