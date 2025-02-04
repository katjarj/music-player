package ui;

import model.Song;
import model.Playlist;

public class Main {
    public static void main(String[] args) throws Exception {
        Song song1 = new Song("/users/katja/Downloads/test.mp3");
        Song song2 = new Song("/users/katja/Downloads/test.mp3");
        Song song3 = new Song("/users/katja/Downloads/test.mp3");
        Playlist playlist = new Playlist();
        playlist.add(song1);
        playlist.add(song2);
        playlist.add(song3);
        for (Song s : playlist.getSongs()) {
            System.out.println(s.getTitle());
        }
    }
}
