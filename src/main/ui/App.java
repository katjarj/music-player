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

        while (true) {

            System.out.println("[V]iew playlist\n[A]dd song\n[R]emove song\n[Q]uit\n");
            System.out.println("INPUT BELOW:");
            inp = reader.next();
            inp = inp.toLowerCase();

            if (inp.equals("v")) {
                viewPlaylist();
            } else if (inp.equals("a")) {
                addSongToPlaylist();
            } else if (inp.equals("r")) {
                removeSongFromPlaylist();
            } else if (inp.equals("q")) {
                closeApp();
            } else {
                System.out.println("\nInvalid input, try again.\n");
            }
        }
    }

    // EFFECTS: neatly prints currently saved playlist,
    // will print "playlist is currently empty" if empty
    public void viewPlaylist() {
        if (playlist.getSongs().isEmpty()) {
            System.out.println("\nPlaylist is currently empty.");
        } else {
            int i = 1;
            System.out.println();
            for (Song s : playlist.getSongs()) {
                System.out.println("[" + i + "] " + s.getTitle() + " - " + s.getArtist());
                i++;
            }
        }
        System.out.println();
    }

    // MODIFIES: this
    // EFFECTS: adds song to playlist based on user inputting song path
    // TODO: fix bug that creates random paths for files
    public void addSongToPlaylist() throws IOException, TagException {
        while (true) {
            try {
                System.out.println("\nEnter file path of song to add: ");
                String path = reader.next();
                Song newSong = new Song(path);
                playlist.add(newSong);
                System.out.println("\nAdded song!\n");
                break;
            } catch (IOException e) {
                System.out.println("\nFile path not found. Try again.");
                continue;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: removes song from playlist based on user inputting song index
    public void removeSongFromPlaylist() {
        if (playlist.getSongs().isEmpty()) {
            System.out.println("\nPlaylist is currently empty.\n");
        } else {
            while (true) {
                System.out.println("\nChoose index of song to remove from playlist:");
                viewPlaylist();
                int choice = reader.nextInt();
                if (choice - 1 >= playlist.getSongs().size()) {
                    System.out.println("\nIndex not in range. Try again.\n");
                    continue;
                } else {
                    Song removed = playlist.getSongs().get(choice - 1);
                    playlist.remove(removed);
                    System.out.println("\nSong removed!\n");
                    break;
                }
            }
        }
    }

    // EFFECTS: shuts down app properly
    public void closeApp() {
        System.out.println("\nClosing app...\n");
        reader.close();
        System.out.println("App closed.\n");
        System.exit(1);
    }
}