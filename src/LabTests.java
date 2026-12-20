public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        }
        else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);

        // normal
        check("normal: isActiveIn after debut", aru.isActiveIn(2020));

        Song a = new Song("A", aru, 185);
        check("normal: duration 185 -> 3:05", a.duration().equals("3:05"));

        a.play();
        check("normal: like after a play returns true", a.like());

        a.play();
        check("normal: likeRate is 0.5", Math.abs(a.likeRate() - 0.5) < 0.0001);

        Playlist p = new Playlist("Test", 5);
        Song b = new Song("B", aru, 100);
        Song c = new Song("C", aru, 200);
        check("normal: add returns true", p.add(a));
        p.add(b);
        p.add(c);
        check("normal: totalSeconds is 485", p.totalSeconds() == 485);

        Song removed = p.remove(0);
        check("normal: remove shifts songs left", removed == a && p.get(0) == b && p.getCount() == 2);

        // boundary
        check("boundary: debutYear 1900 kept", new Artist("X", "y", 1900).getDebutYear() == 1900);
        check("boundary: debutYear 2026 kept", new Artist("X", "y", 2026).getDebutYear() == 2026);
        check("boundary: debutYear 1899 -> 0", new Artist("X", "y", 1899).getDebutYear() == 0);
        check("boundary: seconds 3600 kept", new Song("S", aru, 3600).getSeconds() == 3600);
        check("boundary: seconds 3601 -> 0", new Song("S", aru, 3601).getSeconds() == 0);
        check("boundary: capacity 0 -> 1", new Playlist("P", 0).getCapacity() == 1);
        check("boundary: capacity 101 -> 100", new Playlist("P", 101).getCapacity() == 100);
        check("boundary: isActiveIn debut year itself", aru.isActiveIn(2018));
        check("boundary: moveUp(0) is false", !p.moveUp(0));

        Playlist full = new Playlist("Full", 1);
        full.add(new Song("One", aru, 60));
        check("boundary: add to full playlist is false", !full.add(new Song("Two", aru, 60)));

        // invalid
        check("invalid: null artist name", new Artist(null, "pop", 2000).getName().equals("Unknown artist"));
        check("invalid: blank genre", new Artist("X", "  ", 2000).getGenre().equals("other"));
        check("invalid: null title", new Song(null, aru, 100).getTitle().equals("Untitled"));
        check("invalid: null artist in song", new Song("S", null, 100).getArtist().getName().equals("Unknown artist"));
        check("invalid: unknown length duration", new Song("S", aru, -5).duration().equals("-:--"));
        check("invalid: add null is false", !p.add(null));
        check("invalid: add same object twice is false", !p.add(b));
        check("invalid: get(-1) is null", p.get(-1) == null);
        check("invalid: remove(99) is null", p.remove(99) == null);
        check("invalid: like with no plays is false", !new Song("S", aru, 100).like());
        check("invalid: mostPlayed on empty is null", new Playlist("E", 3).mostPlayed() == null);

        // copy
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("copy: changing getSongs() array does not change playlist", p.get(0) != null);
        check("copy: copy length equals count", p.getSongs().length == p.getCount());

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

    }

}