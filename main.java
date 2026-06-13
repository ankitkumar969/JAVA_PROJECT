import java.util.Random;

// Song class stores title and artist
class Song {

    private String title;
    private String artist;

    // Constructor
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    // Getter methods
    public String getTitle() { return title; }
    public String getArtist() { return artist; }

    // Display format
    public String toString() {
        return title + " - " + artist;
    }
}

// Playlist class manages songs
class Playlist {

    private Song[] songs;   // array of songs
    private int count;      // number of songs

    // Constructor
    public Playlist(int capacity) {
        songs = new Song[capacity];
        count = 0;
    }

    // Add song
    public void addSong(Song s) {
        if (count < songs.length) {
            songs[count++] = s;
            System.out.println("Added: " + s);
        } else {
            System.out.println("Playlist is full!");
        }
    }

    // Shuffle songs
    public void shufflePlaylist() {
        Random random = new Random();
        for (int i = count - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Song temp = songs[i];
            songs[i] = songs[j];
            songs[j] = temp;
        }
    }

    // Display playlist
    public void displayQueue() {
        int number = 1;
        for (Song s : songs) {
            if (s != null) {
                System.out.println(number++ + ". " + s);
            }
        }
    }
}

// Main class starts program
public class Main {

    public static void main(String[] args) {

        // Create playlist
        Playlist playlist = new Playlist(5);

        System.out.println("=== Adding Songs ===");

        // Add songs
        playlist.addSong(new Song("Believer", "Imagine Dragons"));
        playlist.addSong(new Song("Shape of You", "Ed Sheeran"));
        playlist.addSong(new Song("Blinding Lights", "The Weeknd"));
        playlist.addSong(new Song("Levitating", "Dua Lipa"));
        playlist.addSong(new Song("Stay", "The Kid LAROI"));

        // Display playlist
        System.out.println("\nPlaylist:");
        playlist.displayQueue();

        // Shuffle playlist
        System.out.println("\nShuffling Playlist...");
        playlist.shufflePlaylist();

        // Display shuffled playlist
        System.out.println("\nShuffled Playlist:");
        playlist.displayQueue();
    }
}
