package ui;

// play, pause, stop icons sourced from Flaticon.com
// music player icon sourced from Iconduck.com

import model.Song;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

// the GUI for the music player (the part that plays the songs)
public class MediaGUI extends JFrame {

    private SimpleAudioPlayer player;

    // constructor
    public MediaGUI(Song song, SimpleAudioPlayer player) throws IOException {
        setTitle("Song Player");
        setLayout(new BorderLayout());
        this.player = player;

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                try {
                    stopSong();
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        });

        JLabel musicIcon = new JLabel(scaleImage("data/music-icon.png", 200, 200));
        musicIcon.setHorizontalAlignment(JLabel.CENTER);
        musicIcon.setBorder(new EmptyBorder(10, 5, 10, 5));
        add(musicIcon, BorderLayout.NORTH);

        // display song title
        JLabel songText = new JLabel(song.getTitle() + " - " + song.getArtist());
        songText.setFont(new Font("Arial", Font.BOLD, 18));
        songText.setHorizontalAlignment(JLabel.CENTER);
        add(songText, BorderLayout.CENTER);

        // panel with pause, play, stop buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton button1 = createIconButton("", "data/play.png");
        button1.setToolTipText("Resume");
        JButton button2 = createIconButton("", "data/pause.png");
        button2.setToolTipText("Pause");
        JButton button3 = createIconButton("", "data/stop.png");
        button3.setToolTipText("Stop");

        button1.addActionListener(e -> {
            try {
                resumeSong();
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });

        button2.addActionListener(e -> pauseSong());

        button3.addActionListener(e -> {
            try {
                stopSong();
            } catch (Exception e1) {
                e1.printStackTrace();
            }
        });

        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);

        add(buttonPanel, BorderLayout.SOUTH);

        pack();

        playSong();

        setVisible(true);
    }

    // EFFECTS: plays song
    public void playSong() {
        player.play();
    }

    // EFFECTS: pauses song
    public void pauseSong() {
        player.pause();
    }

    // EFFECTS: resumes paused song
    public void resumeSong() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        player.resumeAudio();
    }

    // EFFECTS: stops song
    public void stopSong() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        player.stop();
        dispose();
    }

    // EFFECTS: creates scaled image (separate method to improve code readability)
    private ImageIcon scaleImage(String path, int width, int height) {
        ImageIcon icon = new ImageIcon(path);
        Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    // EFFECTS: creates button with icon
    private JButton createIconButton(String text, String iconPath) {
        JButton button = new JButton(text);
        ImageIcon icon = scaleImage(iconPath, 40, 40); // Scale icons to 40x40
        button.setIcon(icon);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        return button;
    }

}
