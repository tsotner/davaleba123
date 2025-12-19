import java.util.ArrayList;

public class Album {
    private String name;
    private int releaseYear;
    private ArrayList<Music> musics;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public int getReleaseYear() {return releaseYear;}
    public void setReleaseYear(int releaseYear) {this.releaseYear = releaseYear;}

    public ArrayList<Music> getMusics() {return musics;}
    public void setMusics(ArrayList<Music> musics) {this.musics = musics;}

    public Album(String name, int releaseYear, ArrayList<Music> musics) {
        this.name = name;
        this.releaseYear = releaseYear;
        this.musics = musics;
    }

    void addMusic (Music music) {
        musics.add(music);
    }

    void removeMusic (Music music) {
        musics.remove(music);
    }


    void displayInfo () {
        System.out.print(name + " ");
        for (Music music : musics) {
            music.displayInfo();
        }
        System.out.println();
    }
}
