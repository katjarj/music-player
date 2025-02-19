package persistence;

// code sourced, modified from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Song;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestJSON {
    protected void checkSong(String title, String artist, String path, Song song) {
        assertEquals(title, song.getTitle());
        assertEquals(artist, song.getArtist());
        assertEquals(path, song.getPath());
    }
}
