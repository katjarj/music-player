package persistence;

// code sourced, modified from https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Song;
import model.Playlist;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestJSONWriter extends TestJSON {
    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JSONWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    @Test
    void testWriterInvalidFile() {
        try {
            @SuppressWarnings("unused")
            Playlist pl = new Playlist();
            JSONWriter writer = new JSONWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPlaylist() {
        try {
            Playlist pl = new Playlist();
            JSONWriter writer = new JSONWriter("./data/testWriterEmptyPlaylist.json");
            writer.open();
            writer.write(pl);
            writer.close();

            JSONReader reader = new JSONReader("./data/testWriterEmptyPlaylist.json");
            pl = reader.read();
            assertEquals(0, pl.getSongs().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPlaylist() {
        try {
            Playlist pl = new Playlist();
            Song song1 = new Song("data/jazz1.wav");
            song1.setTitle("jazz1");
            song1.setArtist("jazzartist1");
            Song song2 = new Song("data/jazz2.wav");
            song2.setTitle("jazz2");
            song2.setArtist("jazzartist2");
            pl.add(song1);
            pl.add(song2);
            JSONWriter writer = new JSONWriter("./data/testWriterGeneralPlaylist.json");
            writer.open();
            writer.write(pl);
            writer.close();

            JSONReader reader = new JSONReader("./data/testWriterGeneralPlaylist.json");
            pl = reader.read();
            List<Song> songs = pl.getSongs();
            assertEquals(2, songs.size());
            checkSong("jazz1", "jazzartist1", "data/jazz1.wav", songs.get(0));
            checkSong("jazz2", "jazzartist2", "data/jazz2.wav", songs.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}