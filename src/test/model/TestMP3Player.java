package model;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.farng.mp3.TagException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestMP3Player {

    private MP3Player player;
    private Song song;

    @BeforeEach
    void setup() throws IOException, TagException {
        player = new MP3Player();
        song = new Song("data/jazz1.mp3");
    }

    @Test
    void testCtor() {
        assertNull(player.getNowPlaying());
    }

    @Test
    void testLoad() {
        player.loadSong(song);
        assertEquals(song, player.getNowPlaying());
    }

    @Test
    void testPlay() {
        player.playSong();
        assertTrue(player.getPlaying());
    }

    @Test
    void testPause() {
        player.playSong();
        assertTrue(player.getPlaying());
        player.pauseSong();
        assertFalse(player.getPlaying());
    }
    
    @Test
    void testResume() {
        player.playSong();
        assertTrue(player.getPlaying());
        player.pauseSong();
        assertFalse(player.getPlaying());
        player.resumeSong();
        assertTrue(player.getPlaying());
    }

    @Test
    void testStop() {
        player.playSong();
        assertTrue(player.getPlaying());
        player.stopSong();
        assertFalse(player.getPlaying());
    }
}
