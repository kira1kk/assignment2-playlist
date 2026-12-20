public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name;
        if (capacity < 1) {
            capacity = 1;
        } else if (capacity > 100) {
            capacity = 100;
        }
        this.songs = new Song[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song s) {
        if (s == null || count == songs.length) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index >= 0 && index < count) {
            return songs[index];
        }
        else {
            return null;
        }
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[count - 1] = null;
        count--;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index < 1 || index > count - 1) {
            return false;
        }
        Song temp = songs[index];
        songs[index] = songs[index - 1];
        songs[index - 1] = temp;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }

    public Song mostPlayed() {
        int most = 0;
        if (count == 0) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if(songs[i].getPlays() > songs[most].getPlays()) {
                most = i;
            }
        }
        return songs[most];
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    public void printReport() {
        System.out.println(this);
        for (int i = 0; i< count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }

    @Override
    public String toString() {
        return "Playlist: " + name + ", " + count + "/" + getCapacity() + ", " + String.format("%d:%02d", totalSeconds()/60, totalSeconds()%60);
    }

}