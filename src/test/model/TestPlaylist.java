package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import org.farng.mp3.TagException;

import java.util.List;
import java.util.ArrayList;

public class TestPlaylist {

    private Playlist testPlaylist;
    private Song song1;
    private List<Song> testList;

    @BeforeEach
    void setup() throws IOException, TagException {
        testPlaylist = new Playlist();
        song1 = new Song("data/jazz1.mp3");
        testList = new ArrayList<>();
    }

    @Test
    void testCtor() {
        assertEquals(testList, testPlaylist.getSongs());
    }

    @Test
    void testAddSong() {
        testPlaylist.add(song1);
        testList.add(song1);
        assertEquals(testList, testPlaylist.getSongs());

        testPlaylist.add(song1);
        assertEquals(testList, testPlaylist.getSongs());
    }

    @Test
    void testRemoveSong() {
        testPlaylist.add(song1);
        testList.add(song1);
        assertEquals(testList, testPlaylist.getSongs());

        testPlaylist.remove(song1);
        testList.remove(song1);
        assertEquals(testList, testPlaylist.getSongs());
    }
}
