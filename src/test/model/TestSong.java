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
}
