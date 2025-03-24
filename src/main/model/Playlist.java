package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import persistence.Writable;

// a class representing a playlist that contains songs
public class Playlist implements Writable {

    private List<Song> songs;

    // constructor
    public Playlist() {
        songs = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds given song to playlist
    public void add(Song song) {
        if (!songs.contains(song)) {
            songs.add(song);
            EventLog.getInstance().logEvent(
                    new Event("Added song: " + song.getTitle() + " - " + song.getArtist() + " - " + song.getPath()));
        }
    }

    // MODIFIES: this
    // EFFECTS: removes given song from playlist
    public void remove(Song song) {
        songs.remove(song);
        EventLog.getInstance().logEvent(
                new Event("Removed song: " + song.getTitle() + " - " + song.getArtist() + " - " + song.getPath()));
    }

    // EFFECTS: gets songs
    public List<Song> getSongs() {
        return songs;
    }

    // allows for JSON representation
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("songs", songsToJson());
        return json;
    }

    // EFFECTS: returns things in this playlist as a JSON array
    private JSONArray songsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Song s : songs) {
            jsonArray.put(s.toJson());
        }
        EventLog.getInstance().logEvent(
            new Event("Saved playlist to JSON"));
        return jsonArray;
    }
}
