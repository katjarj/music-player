package ui;

import model.Song;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class MediaGUI extends JFrame {

    private Song song;
    private SimpleAudioPlayer player;

    public MediaGUI(SimpleAudioPlayer player) {
        setTitle("Audio Player");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        this.song = song;
        this.player = player;

        // display music icon
        // display name, artist of song
        // add play, pause, resume, stop buttons
        // add listeners for each one
        playSong();
        setVisible(true);
    }

    public void playSong() {
        player.play();
    }

    public void pauseSong() {
        player.pause();
    }

    public void resumeSong() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        player.resumeAudio();
    }

    public void stopSong() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        player.stop();
    }

}
