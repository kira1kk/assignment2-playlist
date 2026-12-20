public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist me = new Artist("me&you", "rock", 2007);

        Song s1 = new Song("The Vows", me, 200);
        Song s2 = new Song("Concrete", me, 300);
        Song s3 = new Song("One day", aru, 378);
        Song s4 = new Song("Kira", aru, 287);

        Artist bad = new Artist(" ", null, 1800);
        Song wrong = new Song(null, null, -5);
        System.out.println("Invalid artist: " + bad);
        System.out.println("Invalid song: " + wrong);

        Playlist p1 = new Playlist("Workout", 10);
        Playlist p2 = new Playlist("Study", 7);

        p1.add(s1);
        p1.add(s3);
        p2.add(s1);
        p2.add(s4);
        p2.add(s2);

        p1.playAll();
        p2.playAll();
        p2.playAll();

        System.out.println("Plays of shared song in Workout: " + p1.get(0).getPlays());
        System.out.println("Plays of shared song in Study: " + p2.get(0).getPlays());
        System.out.println("Same object? " + (p1.get(0) == p2.get(0)));

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        p1.printReport();
        p2.printReport();

        System.out.println("moveUp(2): " + p2.moveUp(2));
        p2.printReport();

        System.out.println("Removed: " + p1.remove(0));
        p1.printReport();

        System.out.println("Most played in Study: " + p2.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("Copy[0] after changing it: " + copy[0]);
        System.out.println("Playlist still has: " + p1.get(0));
    }
}