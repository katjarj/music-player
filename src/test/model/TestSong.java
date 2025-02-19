package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class TestSong {

    Song song1;
    Song song2;
    Song song3;

    @BeforeEach
    void runBefore() throws IOException {
        song1 = new Song("data/jazz1.wav");
        song2 = new Song("data/jazz2.wav");
        song3 = new Song("data/jazz3.wav");
    }

    @Test
    void testCtor() {
        assertEquals("data/jazz1.wav", song1.getPath());
        assertEquals("data/jazz2.wav", song2.getPath());
        assertEquals("data/jazz3.wav", song3.getPath());
    }

    @Test
    void testSetTitle() {
        String title = "Jazz1";
        song1.setTitle(title);
        assertEquals(title, song1.getTitle());
        song2.setTitle("");
        assertEquals("Unknown Song", song2.getTitle());
    }

    @Test 
    void testSetArtist() {
        String artist = "Jazz Artist";
        song2.setArtist(artist);
        assertEquals(artist, song2.getArtist());
        song1.setArtist("");
        assertEquals("Unknown Artist", song1.getArtist());
    }

    @Test
    void testToString() {
        song1.setTitle("jazz1");
        song1.setArtist("artist1");
        assertEquals("jazz1 - artist1 - data/jazz1.wav", song1.toString());
    }
}
