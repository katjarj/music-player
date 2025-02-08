package ui;

import java.io.IOException;
import java.util.Scanner;

import org.farng.mp3.TagException;

import model.Song;
import model.Playlist;

public class App {

    private Playlist playlist;
    private Scanner reader;
    private String inp;

    public App() throws IOException, TagException {
        playlist = new Playlist();
        reader = new Scanner(System.in);

        System.out.println("\nMP3 PLAYER\n");
        System.out.println("[V]iew playlist\n[A]dd song\n[R]emove song\n[Q]uit\n");
        System.out.println("INPUT:\t");

        inp = reader.next();
        inp = inp.toLowerCase();

        while (!inp.equals("q")) {

            if (inp.equals("v")) {
                viewPlaylist();
            } else if (inp.equals("a")) {
                addSongToPlaylist();
            } else if (inp.equals("r")) {
                removeSongFromPlaylist();
            } else {
                System.out.println("choose other input");
            }
            inp = reader.next();
            inp = inp.toLowerCase();
        }

        closeApp();
    }

    // EFFECTS: neatly prints currently saved playlist,
    // will print "playlist is currently empty" if empty
    public void viewPlaylist() {
        if (playlist.getSongs().isEmpty()) {
            System.out.println("Playlist is currently empty.");
        } else {
            int i = 1;
            for (Song s : playlist.getSongs()) {
                System.out.println("[" + i + "] " + s.getTitle() + " - " + s.getArtist());
                i++;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: adds song to playlist based on user inputting song path
    public void addSongToPlaylist() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: removes song from playlist based on user inputting song index
    public void removeSongFromPlaylist() {
        // stub
    }

    // EFFECTS: shuts down app properly
    public void closeApp() {
        System.out.println("Closing app...");
        reader.close();
        System.exit(1);
    }
}