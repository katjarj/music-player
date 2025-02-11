package model;

import uk.co.caprica.vlcj.component.AudioMediaPlayerComponent;
import uk.co.caprica.vlcj.player.MediaPlayer;
import uk.co.caprica.vlcj.player.MediaPlayerEventAdapter;

public class MP3Player {

    private AudioMediaPlayerComponent audioPlayerComponent;
	private MediaPlayer audioPlayer;

    private Song nowPlaying;
    private boolean playing;

    // constructor
    public MP3Player() {
        audioPlayerComponent = new AudioMediaPlayerComponent();
		audioPlayer = audioPlayerComponent.getMediaPlayer();
        playing = false;
    }

    // MODIFIES: this
    // EFFECTS: loads given song into this player
    public void loadSong(Song s) {
        
    }

    // MODIFIES: this
    // EFFECTS: plays current song, sets playing to true
    public void playSong() {
        
        }
    }

    // MODIFIES: this
    // EFFECTS: pauses current song, sets playing to false
    public void pauseSong() {
        
    }

    // REQUIRES: song has already started
    // MODIFIES: this
    // EFFECTS: resumes current song, sets playing to true
    public void resumeSong() {
        
    }

    // MODIFIES: this
    // EFFECTS: stops current song, sets playing to false
    public void stopSong() {
        
    }

    // getters
    
    public Song getNowPlaying() {
        return null;
    }
}
