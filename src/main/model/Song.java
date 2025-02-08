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

        // checks for two standard types of MP3 metadata tags;
        // if not found, uses file path as song name
        if (mp3file.hasID3v1Tag()) {
            AbstractID3v1 tag = mp3file.getID3v1Tag();
            title = tag.getSongTitle();
            artist = tag.getLeadArtist();
        } else if (mp3file.hasID3v2Tag()) {
            AbstractID3v2 tag = mp3file.getID3v2Tag();
            title = tag.getSongTitle();
            artist = tag.getLeadArtist();
        } else {
            System.out.println("\nFile has no tag. File path will be used as title.");
            title = path;
            artist = "";
        }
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
