public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAILED: " + name);
        }
    }


    public static void main(String[] args) {
        Artist artist = new Artist("Eminem", "rap", 2000);
        Song song = new Song("Without me", artist, 280);

        //normal
        check("Artist debut year", artist.getDebutYear() == 2000);
        check("Artist name", artist.getName().equals("Eminem"));
        check("Song title", song.getTitle().equals("Without me"));
        check("Song Artist", song.getArtist() == artist);


        Playlist playlist1 = new Playlist("Player", 100);
        Artist artist1 = new Artist("Eminem", "rap", 1900);
        Song song1 = new Song("Without me", artist, 3600);

        //boundary
        check("Playlist capacity", playlist1.getCapacity() == 100);
        check("Song duration", song1.getSeconds() == 3600);
        check("Artist debut year", artist1.getDebutYear() == 1900);


        Playlist invalidPlaylist = new Playlist("", -1);
        Artist invalidArtist = new Artist(null, "", -1);
        Song invalidSong = new Song("", null, 40000);

        //invalid
        check("Song duration", invalidSong.getSeconds() == 0);
        check("Null artist name", invalidArtist.getName().equals("Unknown artist"));
        check("Negative capacity", invalidPlaylist.getCapacity() == 1);

        //getSongs()
        playlist1.add(song);
        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        check("getSongs() returns copy", playlist1.get(0) == song);


        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
