public class Song {
    private String title;
    private String artist;
    private String album;
    private String genre;
    private int totalrating;
    private int numRatings;

    //constructor
    public Song(String title, String artist, String album, String genre) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.genre = genre;
        this.totalrating = 0;
        this.numRatings = 0;
    }

    //Missing Getter causing error in music library
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }
    
    public String getAlbum() {
        return album;
    }

    public String getGenre() {
        return genre;
    }
    //add rating to song
    public void addRating(int rating) {
        if (rating >= 1 && rating <= 5) { //ensures only int rating are input
            totalrating += rating;
            numRatings++;
        } else {
            System.out.println("Rating must be between 1-5.");
        }
    }
    //get Average Rating
    public double getAverageRating() {
        if (numRatings == 0) {
            return 0.0;
        }
        return (double) totalrating / numRatings;
    }
    //Get song info
    public String getInfo() {
        return title + " by " + artist + " Album: " + album + " Genre: " + genre + " Average Rating "
                + getAverageRating();
    }

    @Override//error java output was in default object string instead of my song objects
    public String toString() {
        return getInfo();
    }
}
