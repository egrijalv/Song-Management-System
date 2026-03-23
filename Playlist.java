import java.util.ArrayList;

public class Playlist {

    private String name;
    private ArrayList<Song> songs;

    //constructor
    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    //Add a song to playlist
    public void addSong(Song song) {
        songs.add(song); //kept getting error becuase of Song instead of song//
    }

    //Remove a song from playlist
    public void removeSong(Song song) {
        songs.remove(song);
    }

    //need to be able to display songs in playlist
    public void displaySongs() {
        System.out.println("Playlist: " + name);
        if (songs.isEmpty()) {//checks for empty playlist
            System.out.println("No songs in the playlist.");
        }
        for (Song song : songs) { //display song
            System.out.println(song);
        }
    }

    public ArrayList<Song> getSongs() {
        return songs;
    }

    public String getName() {//need to add for User class due to causing error
        return name;
    }

    public ArrayList<Song> searchAlbum(String albumName) {//needed to add to be able to search for genre inindividual playlits
        ArrayList<Song> results = new ArrayList<>();
        for (Song song : songs) {
            if (song.getAlbum().equalsIgnoreCase(albumName)) {
                results.add(song);
            }
        }
        return results;
    }
}
