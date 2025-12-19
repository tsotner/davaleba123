import java.util.ArrayList;
import java.util.Random;

public class MusicLibrary {
    private ArrayList <Artist> artists;
    private ArrayList <Album> albums;
    private ArrayList <Music> songs;

    public ArrayList<Artist> getArtists() {return artists;}
    public void setArtists(ArrayList<Artist> artists) {this.artists = artists;}

    public ArrayList<Album> getAlbums() {return albums;}
    public void setAlbums(ArrayList<Album> albums) {this.albums = albums;}

    public ArrayList<Music> getSongs() {return songs;}
    public void setSongs(ArrayList<Music> songs) {this.songs = songs;}

    public MusicLibrary(ArrayList<Artist> artists, ArrayList<Album> albums, ArrayList<Music> songs) {
        this.artists = artists;
        this.albums = albums;
        this.songs = songs;
    }

    void addMusic (Music music) {songs.add(music);}
    void removeMusic (Music music) {songs.remove(music);}

    void addAlbum (Album album) {albums.add(album);}
    void removeAlbum (Album album) {albums.remove(album);}

    void addArtist (Artist artist) {artists.add(artist);}
    void removeArtist (Artist artist) {artists.remove(artist);}

    Music searchMusic (String title) {
        for (Music music : songs) {
            if (music.getTitle() == title) {
                return music;
            }
        }
        return null;
    }

    Music giveRandomMusic () {
        Random rand = new Random();
        int num = rand.nextInt(songs.size());
        return songs.get(num);
    }
}
