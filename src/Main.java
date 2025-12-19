import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Music music1 = new Music("title1", 100, "genre1");
        Music music2 = new Music("title2", 90, "genre2");
        Music music3 = new Music("title3", 80, "genre2");
        Music music4 = new Music("title4", 80, "genre1");
        Music music5 = new Music("title5", 40, "genre3");
        Music music6 = new Music("title6", 70, "genre3");
        Music music7 = new Music("title7", 50, "genre4");
        Music music8 = new Music("title8", 100, "genre1");

        ArrayList<Music> music12 = new ArrayList<>();
        music12.add(music1);
        music12.add(music2);
        Album album1 = new Album("nameAlbum1", 1990, music12);

        ArrayList<Music> music34 = new ArrayList<>();
        music34.add(music1);
        music34.add(music2);
        Album album2 = new Album("nameAlbum2", 2000, music34);

        ArrayList<Music> music56 = new ArrayList<>();
        music56.add(music1);
        music56.add(music2);
        Album album3 = new Album("nameAlbum3", 2010, music56);

        ArrayList<Music> music78 = new ArrayList<>();
        music78.add(music1);
        music78.add(music2);
        Album album4 = new Album("nameAlbum4", 1980, music78);



        ArrayList<Album> albums1 = new ArrayList<>();
        albums1.add(album1);
        albums1.add(album2);
        Artist artist1 = new Artist("nameArist1", albums1);

        ArrayList<Album> albums2 = new ArrayList<>();
        albums1.add(album3);
        albums1.add(album4);
        Artist artist2 = new Artist("nameArist2", albums2);



        ArrayList<Music> musics = new ArrayList<>();
        musics.add(music1);
        musics.add(music2);
        musics.add(music3);
        musics.add(music4);
        musics.add(music5);
        musics.add(music6);
        musics.add(music7);
        musics.add(music8);

        ArrayList<Album> albums = new ArrayList<>();
        albums.add(album1);
        albums.add(album2);
        albums.add(album3);
        albums.add(album4);

        ArrayList<Artist> artists = new ArrayList<>();
        artists.add(artist1);
        artists.add(artist2);

        MusicLibrary musicLibrary = new MusicLibrary(artists, albums, musics);

        musicLibrary.giveRandomMusic().displayInfo();
    }
}