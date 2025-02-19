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
            checkThingy("jazz1", "jazzartist1", songs.get(0));
            checkThingy("jazz1", "jazzartist2", songs.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}