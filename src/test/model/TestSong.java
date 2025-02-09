package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import org.farng.mp3.TagException;

public class TestSong {

    Song song1;
    Song song2;
    Song song3;

    @BeforeEach
    void runBefore() throws IOException, TagException {
        song1 = new Song("data/jazz1.mp3");
        song2 = new Song("data/jazz2.mp3");
        song3 = new Song("data/jazz3.mp3");
    }

    @Test
    void testCtor() {
        assertEquals("Jazz Song 1", song1.getTitle());
        assertEquals("Artist 1", song1.getArtist());
    }

    @Test
    void testSetGenericTitle() {
        song2.setGenericTitle();
        assertEquals("data/jazz2.mp3", song2.getTitle());
        assertEquals("", song2.getArtist());
    }
}
