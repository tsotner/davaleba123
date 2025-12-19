public class Music extends Playable{
    private String title;
    private int duration;
    private String genre;

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public int getDuration() {return duration;}
    public void setDuration(int duration) {this.duration = duration;}

    public String getGenre() {return genre;}
    public void setGenre(String genre) {this.genre = genre;}

    public Music(String title, int duration, String genre) {
        this.title = title;
        this.duration = duration;
        this.genre = genre;
    }

    void play () {
        System.out.println("Playing music");
    }

    void stop () {
        System.out.println("Stopping music");
    }

    void displayInfo () {
        System.out.print(title + " ");
        System.out.print(duration + " ");
        System.out.println(genre);
    }
}
