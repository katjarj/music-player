package model;

import java.util.List;
import java.util.ArrayList;

public class Playlist {
    
    List<Song> songs;

    // constructor
    public Playlist() {
        songs = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds given song to playlist
    public void addSong(Song song) {
        
    }

    // MODIFIES: this
    // EFFECTS: removes given song from playlist
    public void removeSong(Song song) {
        
    }

    // EFFECTS: gets songs
    public List<Song> getSongs() {
        return songs;
    }
}
