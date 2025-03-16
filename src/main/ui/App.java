package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Song;
import model.Playlist;

import persistence.JSONWriter;
import persistence.JSONReader;

// the terminal-based application (created in phase 1)
public class App {

    private static final String JSON_STORE = "./data/playlist.json";

    private Playlist playlist;
    private Scanner reader;
    private String inp;

    private JSONWriter jsonWriter;
    private JSONReader jsonReader;

    public App() throws IOException {
        playlist = new Playlist();
        reader = new Scanner(System.in);
        jsonWriter = new JSONWriter(JSON_STORE);
        jsonReader = new JSONReader(JSON_STORE);

        System.out.println("\nMP3 PLAYER\n");

        while (true) {

            System.out.println("[V]iew playlist\n[A]dd song\n[R]emove song\n[S]ave playlist\n[L]oad playlist from file\n[Q]uit\n");
            System.out.println("INPUT BELOW:");
            inp = reader.nextLine();
            inp = inp.toLowerCase();

            if (inp.equals("v")) {
                viewPlaylist();
                continue;
            } else if (inp.equals("a")) {
                addSongToPlaylist();
                continue;
            } else if (inp.equals("r")) {
                removeSongFromPlaylist();
                continue;
            } else if (inp.equals("s")) {
                savePlaylist();
                continue;
            } else if (inp.equals("l")) {
                loadPlaylist();
                continue;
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
            System.out.println("\nPlaylist is currently empty.\n");
        } else {
            viewSongsToPlay();
        }
    }

    public void viewSongsToPlay() {
        seeAllSongs();
        while (true) {
            System.out.println("\nWould you like to play a song? (Y/N)");
            inp = reader.next().toLowerCase();
            if (inp.equals("n")) {
                break;
            } else if (inp.equals("y")) {
                chooseSong();
                break;
            } else {
                System.out.println("\nInvalid choice, try again.\n");
                continue;
            }
        }
    }

    public void seeAllSongs() {
        System.out.println();
        for (Song s : playlist.getSongs()) {
            System.out.println(s.toString());
        }
    }

    public void chooseSong() {
        while (true) {
            System.out.println("\nChoose index of song to play or 0 to quit:");
            int choice = reader.nextInt();
            if (choice - 1 >= playlist.getSongs().size()) {
                System.out.println("\nIndex not in range. Try again.\n");
                continue;
            } else if (choice == 0) {
                break;
            } else {
                Song chosenSong = playlist.getSongs().get(choice - 1);
                useMediaPlayer(chosenSong);
                closeApp();
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: adds song to playlist based on user inputting song path
    public void addSongToPlaylist() throws IOException {
        while (true) {
            try {
                System.out.println("\nEnter file path of song to add: ");
                String path = reader.nextLine();
                Song newSong = new Song(path);

                System.out.println("\nEnter song title: ");
                String songTitle = reader.nextLine();
                newSong.setTitle(songTitle);

                System.out.println("\nEnter song artist: ");
                String songArtist = reader.nextLine();
                newSong.setArtist(songArtist);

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
                seeAllSongs();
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

    public void useMediaPlayer(Song song) {
        try {
            SimpleAudioPlayer audioPlayer = new SimpleAudioPlayer(song.getPath());

            audioPlayer.play();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\nMusic Controller:");
                System.out.println("1. pause");
                System.out.println("2. resume");
                System.out.println("3. restart");
                System.out.println("4. stop");
                int c = Integer.parseInt(sc.nextLine());
                audioPlayer.gotoChoice(c);
                if (c == 4)
                    break;
            }
            sc.close();
        }

        catch (Exception ex) {
            System.out.println("Error with playing sound.");
            ex.printStackTrace();

        }
    }

    // EFFECTS: saves the playlist to file
    private void savePlaylist() {
        try {
            jsonWriter.open();
            jsonWriter.write(playlist);
            jsonWriter.close();
            System.out.println("Saved playlist to " + JSON_STORE + "\n");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE + "\n");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads playlist from file
    private void loadPlaylist() {
        try {
            playlist = jsonReader.read();
            System.out.println("Loaded playlist from " + JSON_STORE + "\n");
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE + "\n");
        }
    }
}