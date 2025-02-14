package model;

import java.util.List;
import java.util.ArrayList;

// a class representing a playlist that contains songs
public class Playlist {

    List<Song> songs;

    // constructor
    public Playlist() {
        songs = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds given song to playlist
    public void add(Song song) {
        if (!songs.contains(song)) {
            songs.add(song);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes given song from playlist
    public void remove(Song song) {
        songs.remove(song);
    }

    // EFFECTS: gets songs
    public List<Song> getSongs() {
        return songs;
    }
}
