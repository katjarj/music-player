package model;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class MP3Player {

    private Song nowPlaying;
    private Boolean isPaused;

    // constructor
    public MP3Player() {
        isPaused = false;
    }

    public void loadSong(Song s) {
        nowPlaying = s;
    }

    public void playSong() throws FileNotFoundException {
        // play current song
    }

    public void pauseSong() {
        // pause current song
        isPaused = true;
    }

    public void resumeSong() {
        // resume current song
        isPaused = false;
    }

    public void stopSong() {
        // stop current song
    }
}
