import java.util.ArrayList;

public class MusicLibrary {

    private ArrayList<Song> inventory;
    private ArrayList<Playlist> playlists;

    //constructor keeps track of songs in library and playlists
    public MusicLibrary() {
        inventory = new ArrayList<>();
        playlists = new ArrayList<>();
    }
    //adds song to library
    public void addSongInventory(Song song) {//already had addSong in playlist file causing problem
        inventory.add(song);
    }
    //removes song from library
    public void removeSongInventory(Song song) {
        inventory.remove(song);
    }
    //Searches for title of song
    public ArrayList<Song> searchTitle(String title) {
        ArrayList<Song> results = new ArrayList<>();
        for (Song song : inventory) {
            if (song.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(song);
            }
        }
        return results;
    }
    //Searches by artist
    public ArrayList<Song> searchArtist(String artist) {
        ArrayList<Song> results = new ArrayList<>();
        for (Song song : inventory) {
            if (song.getArtist().toLowerCase().contains(artist.toLowerCase())) {
                results.add(song);
            }
        }
        return results;
    }
    //Search by Album
    public ArrayList<Song> searchAlbum(String album) {
        ArrayList<Song> results = new ArrayList<>();
        for (Song song : inventory) {
            if (song.getAlbum().toLowerCase().contains(album.toLowerCase())) {
                results.add(song);
            }
        }
        return results;
    }
    //filter by genre
    public ArrayList<Song> filterGenre(String genre) {
        ArrayList<Song> results = new ArrayList<>();
        for (Song song : inventory) {
            if (song.getGenre().equalsIgnoreCase(genre)) {
                results.add(song);
            }
        }
        return results;
    }
    //Create playlist and keeps track of created playlist user made
    public Playlist createPlaylist(String name) {
        Playlist playlist = new Playlist(name);
        playlists.add(playlist);
        return playlist;
    }
}
