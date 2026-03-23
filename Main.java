//test cases for protoype of core features//
public class Main {
    public static void main(String[] args) {
        //Creating music library in MusicLibrary.java
        MusicLibrary library = new MusicLibrary();

        //Create songs in MusicLibaray.java
        Song s1 = new Song("Orchard", "Windhand", "Soma", "Doom Metal");
        Song s2 = new Song("Them Bones", "Alice in Chains", "Dirt", "Grunge");
        Song s3 = new Song("Prison Song", "System Of A Down", "Toxicity", "Numetal");
        Song s4 = new Song("Corvus Corax", "Horror Vacui", "In Darkness You Will Feel Alright", "Gothic");
        Song s5 = new Song("Teenagers", "My Chemical Romance", "The Black Parade", "Emo");

        //add to library in MusicLibrary.java
        library.addSongInventory(s1);
        library.addSongInventory(s2);
        library.addSongInventory(s3);
        library.addSongInventory(s4);
        library.addSongInventory(s5);

        //Creates username for user.java
        User user = new User("Estabone");

        //Creates user personal playlist in user.java
        user.createPlaylist("The Sauce");

        //adds song to personal playlist in user.java
        user.addSongtoPlaylist("The Sauce", s1);
        user.addSongtoPlaylist("The Sauce", s2);
        user.addSongtoPlaylist("The Sauce", s4);

        //rate song in user.java
        user.rateSong(s1, 5);
        user.rateSong(s2, 4);
        user.rateSong(s3, 4);
        user.rateSong(s4, 5);
        user.rateSong(s5, 5);

        //display users playlist
        System.out.println("USERS PLAYLIST");
        user.displayPlaylists();

        //Test search by album in playlists
        System.out.println("SEARCH playlist BY ALBUM 'Dirt' ");

        Playlist playlist = user.getPlaylist("The Sauce");//getting error in searching playlist?
        if (playlist != null) {
            for (Song song : playlist.searchAlbum("Dirt")) {
                System.out.println(song.getInfo());
            }
        } else {
            System.out.println("Playlis not Found :(. ");
        }

        //test search by title
        System.out.println("SEARCH PLAYLIST BY TITLE 'Them Bones' ");
        for (Song song : library.searchTitle("Them Bones")) {
            System.out.println(song);
        }

        //test search by artist
        System.out.println("SEARCH PLAYLIST BY ARTIST 'Horror Vacui' ");
        for (Song song : library.searchArtist("Horror Vacui")) {
            System.out.println(song);
        }
         //test search by genre
        System.out.println("SEARCH PLAYLIST BY GENRE 'Doom metal' ");
        for (Song song : library.filterGenre("Doom Metal")) {
            System.out.println(song);
        }
    }

    }

