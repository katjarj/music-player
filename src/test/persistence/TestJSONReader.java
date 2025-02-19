package persistence;

// code sourced, modified from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Playlist;
import model.Song;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestJSONReader extends TestJSON {

    @Test
    void testReaderNonExistentFile() {
        JSONReader reader = new JSONReader("./data/noSuchFile.json");
        try {
            @SuppressWarnings("unused")
            Playlist pl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyPlaylist() {
        JSONReader reader = new JSONReader("./data/testReaderEmptyPlaylist.json");
        try {
            Playlist playlist = reader.read();
            assertEquals(0, playlist.getSongs().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralPlaylist() {
        JSONReader reader = new JSONReader("./data/testReaderGeneralPlaylist.json");
        try {
            Playlist playlist = reader.read();
            List<Song> songs = playlist.getSongs();
            assertEquals(2, songs.size());
            checkSong("jazz1", "jazzartist1", "data/jazz1.wav", songs.get(0));
            checkSong("jazz2", "jazzartist2", "data/jazz2.wav", songs.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}