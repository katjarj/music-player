package ui;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import model.EventLog;
import model.Event;
import model.Playlist;
import model.Song;
import persistence.JSONReader;
import persistence.JSONWriter;

// swing-based GUI -- this part is for the playlist management window
public class SwingApp extends JFrame {

    private static final String JSON_STORE = "./data/playlist.json";

    private Playlist playlist;

    private JSONWriter jsonWriter;
    private JSONReader jsonReader;

    private EventLog eventLog;

    // interactive list of songs
    private JList<String> playlistArea;

    // backend model of list
    private DefaultListModel<String> playlistModel;

    // constructor
    public SwingApp() {
        playlist = new Playlist();
        jsonWriter = new JSONWriter(JSON_STORE);
        jsonReader = new JSONReader(JSON_STORE);

        // basic window details
        setTitle("Music Player");
        setSize(400, 300);
        setLocation(200, 200);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        // window listener for custom close behavior
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                eventLog = EventLog.getInstance();
                System.out.println("\nEVENT LOG:\n");
                for (Event e : eventLog) {
                    System.out.println(e.getDescription());
                }
                System.out.println();
                System.exit(0); // Ensures application exits
            }
        });

        // playlist viewing area
        playlistModel = new DefaultListModel<>();
        playlistArea = new JList<>(playlistModel);
        add(new JScrollPane(playlistArea), BorderLayout.CENTER); // allow scrolling

        // panel of buttons along bottom of app (separated into two rows)

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JButton addButton = new JButton("Add Song");
        addButton.setToolTipText("Add a local file to the playlist.");
        JButton removeButton = new JButton("Remove Song");
        removeButton.setToolTipText("Remove the selected/highlighted song from the playlist.");
        JButton saveButton = new JButton("Save Playlist");
        saveButton.setToolTipText("Save the current playlist to file.");
        JButton loadButton = new JButton("Load Playlist");
        loadButton.setToolTipText("Load your saved playlist from file.");
        JButton startPlayerButton = new JButton("Start Music Player");
        startPlayerButton.setToolTipText("Begin playback for the selected/highlighted song.");

        gbc.gridy = 0; // first row
        gbc.gridx = 0; // first column
        buttonPanel.add(addButton, gbc);

        gbc.gridx = 1; // second column
        buttonPanel.add(removeButton, gbc);

        gbc.gridy = 1; // second row
        gbc.gridx = 0; // first column
        buttonPanel.add(saveButton, gbc);

        gbc.gridx = 1; // second column
        buttonPanel.add(loadButton, gbc);

        gbc.gridy = 2; // third row
        gbc.gridx = 0; // first column
        gbc.gridwidth = 2;
        buttonPanel.add(startPlayerButton, gbc);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addSongToPlaylist());
        removeButton.addActionListener(e -> removeSongFromPlaylist());
        saveButton.addActionListener(e -> savePlaylist());
        loadButton.addActionListener(e -> loadPlaylist());
        startPlayerButton.addActionListener(e -> pickSong());

        setVisible(true);
        viewPlaylist();
    }

    // EFFECTS: like a "refresh" button for the user's view of the current playlist
    private void viewPlaylist() {
        playlistModel.clear(); // prevents loading the same song into model twice
        int index = 1;
        for (Song s : playlist.getSongs()) {
            playlistModel.addElement("[" + index + "] " + s.toString());
            index++;
        }
        if (playlistModel.isEmpty()) {
            playlistModel.addElement("Playlist is currently empty.");
        }
    }

    // EFFECTS: if a song is highlighted, start the media player for the song;
    // otherwise, open a dialog saying there is no song selected
    private void pickSong() {
        String selected = playlistArea.getSelectedValue();
        int index = playlistArea.getSelectedIndex();
        if (selected != null) {
            useMediaPlayer(playlist.getSongs().get(index));
        } else {
            JOptionPane.showMessageDialog(this, "No song selected.");
        }
        viewPlaylist();
    }

    // EFFECTS: adds song to playlist based on inputted file path, title, and artist
    private void addSongToPlaylist() {
        String path = JOptionPane.showInputDialog(this, "Enter file path of song:");
        String title = JOptionPane.showInputDialog(this, "Enter song title:");
        String artist = JOptionPane.showInputDialog(this, "Enter song artist:");
        try {
            Song newSong = new Song(path);
            newSong.setTitle(title);
            newSong.setArtist(artist);
            playlist.add(newSong);
            JOptionPane.showMessageDialog(this, "Song added successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error adding song. Try again.");
        }
        viewPlaylist();
    }

    // EFFECTS: if a song is highlighted/selected, remove the selected song;
    // if the playlist is empty, open a dialog saying the playlist is empty;
    // otherwise, open a dialog saying there is no song selected
    private void removeSongFromPlaylist() {
        if (playlist.getSongs().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Playlist is currently empty.");
        } else {
            String selected = playlistArea.getSelectedValue();
            int index = playlistArea.getSelectedIndex();
            if (selected != null) {
                JOptionPane.showMessageDialog(this, "Song removed successfully!");
                playlistModel.removeElement(selected);
                playlist.remove(playlist.getSongs().get(index));
            } else {
                JOptionPane.showMessageDialog(this, "No song selected.");
            }
        }
        viewPlaylist();
    }

    // EFFECTS: saves current playlist to file
    private void savePlaylist() {
        try {
            jsonWriter.open();
            jsonWriter.write(playlist);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Playlist saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving playlist.");
        }
        viewPlaylist();
    }

    // EFFECTS: loads playlist from file
    private void loadPlaylist() {
        try {
            playlist = jsonReader.read();
            JOptionPane.showMessageDialog(this, "Playlist loaded successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading playlist.");
        }
        viewPlaylist();
    }

    // opens the audio player and the music player GUI for the given song
    public void useMediaPlayer(Song song) {
        try {
            SimpleAudioPlayer audioPlayer = new SimpleAudioPlayer(song.getPath());
            new MediaGUI(song, audioPlayer);
        }

        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error with playing sound.");
        }
    }
}
