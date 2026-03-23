import java.util.ArrayList;

public class User {
    private String username;
    private ArrayList<Playlist> playlists;

    //constructor
    public User(String username) {
        this.username = username;
        this.playlists = new ArrayList<>();
    }

    public String getUsername() {//needed to add causing warning in code
        return username;
    }

    //creates user playlist
    public void createPlaylist(String name) {
        playlists.add(new Playlist(name));
    }

    //adds song to specifc user playlist
    public void addSongtoPlaylist(String playlistName, Song song) {
        for (Playlist p : playlists) {
            if (p.getName().equalsIgnoreCase(playlistName)) {//error in get name?
                p.addSong(song);
                return;
            }
        }
        System.out.println("Playlist not Found!");
    }

    //Allows user to rate a song
    public void rateSong(Song song, int rating) {
        song.addRating(rating);
    }

    //Main method was not finding user created playlist fix needed to be added
    public Playlist getPlaylist(String name) {
        for (Playlist p : playlists) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
    
    //Displays users playlist
    public void displayPlaylists() {
        for (Playlist p : playlists) {
            p.displaySongs();
            System.out.println();
        }
    }
}
