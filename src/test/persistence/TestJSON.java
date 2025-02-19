package persistence;

// code sourced, modified from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Song;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestJSON {
    protected void checkThingy(String title, String artist, Song song) {
        assertEquals(title, song.getTitle());
        assertEquals(artist, song.getArtist());
    }
}
