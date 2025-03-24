# My Personal Project: Music Player

## Proposal

This app is created for the CPSC 210 term project assignment. It is a music player that allows a user to add/remove songs from a playlist and play, pause, resume, or stop a selected song.

What will the application do?
- Allow users to view a list of WAV files in a user-created playlist
- Allow users to play, pause, resume, and stop songs
- Allow users to add and remove songs from their playlist

Who will use the app?
- Anyone who wants a simple way to play locally stored music on their computer

Why is this project of interest to me?
- I'm very passionate about music (both playing and listening to it)
- I'm interested in the inner workings of how a program in Java can play audio files

## User Stories

- As a user, I want to add an arbitrary number of songs to my playlist
- As a user, I want to view a list of all the songs in my playlist
- As a user, I want to individually play the songs in my playlist
- As a user, I want to pause, resume, and stop a song as it's playing
- As a user, I want to have the option of saving my playlist to a file before quitting the application
- As a user, I want to have the option of loading a playlist from a file

## Usage Instructions

### Main Menu:

- To **add** a song to your playlist: Click the "Add Song" button, then enter the song path (absolute or relative), followed by the song title and artist.
- To **remove** a song from your playlist: Select (click) the song you wish to remove, then click the "Remove Song" button.
- To **load** a playlist from file: Click the "Load Playlist" button.
- To **save** your current playlist to file: Click the "Save Playlist" button.
- To **play** a song: Select (click) the song you wish to play, then click the "Start Music Player" button.
- To **exit** the program: Simply close the window.
- If needed, hover over any of the buttons and a tooltip will appear with more information.

### Music Player Menu:

- The selected song will automatically play upon starting the music player.
- To **pause** the song: Click the middle button (with the pause icon).
- To **resume** a paused song: Click the left button (with the play icon).
- To **stop** playback and close the player: Click the right button (with the stop icon) or close the window.
- If needed, hover over any of the three buttons and a tooltip will appear with the button's associated action.

### Sample Event Log

As required for Phase 4: Part 2 of this project, here is a sample of the log that might be printed upon closing the app:
    
    EVENT LOG:

    Added song: JazzSong - ArtistName - data/jazz1.wav
    Added song: Second Jazz Song - AnotherArtist - data/jazz2.wav
    Removed song: JazzSong - ArtistName - data/jazz1.wav
    Saved playlist to JSON

### UML Diagram Reflection

As required for Phase 4: Part 3 of this project, I've reflected upon the UML diagram I created, and I've realized a way that I could refactor this code in a future version of this project.

Since there is a lot of duplication between the `App` and `SwingApp` classes (as they are both used for the same purpose, but with UI in the terminal and using Swing, respectively), I could rename `App` to `TerminalApp` and have both `TerminalApp` and `SwingApp` extend an abstract class `App`.

With this change, I no longer need to have the duplicate fields referring to `Playlist`, `JSONReader`, and `JSONWriter`, which simplifies the connections between my classes.