import java.util.ArrayList;

public class Artist {
    private String name;
    private ArrayList<Album> albums;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public ArrayList<Album> getAlbums() {return albums;}
    public void setAlbums(ArrayList<Album> albums) {this.albums = albums;}

    public Artist(String name, ArrayList<Album> albums) {
        this.name = name;
        this.albums = albums;
    }

    void addAlbum (Album album) {
        albums.add(album);
    }

    void removeAlbum (Album album) {
        albums.remove(album);
    }

    void displayInfo () {
        System.out.print(name + " ");
        for (Album album : albums) {
            album.displayInfo();
        }
        System.out.println();
    }
}
