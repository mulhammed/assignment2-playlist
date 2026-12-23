public class Main {
    public static void main(String[] args){
        Artist artist1 = new Artist("Eminem", "rap", 1991);
        Artist artist2 = new Artist("Max", "classic", 2010);

        Song song1 = new Song("Mukhammed", artist1, 180);
        Song song2 = new Song("Winter", artist1, 256);
        Song song3 = new Song("2026", artist2, 154);
        Song song4 = new Song("Snowman", artist2, 179);


        Artist invalidArtist = new Artist("", "", 1899);
        Song invalidSong = new Song("", invalidArtist, 3601);

        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist playlist1 = new Playlist("favoutite", 6);
        Playlist playlist2 = new Playlist("fun", 6);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist2.add(song3);
        playlist2.add(song4);

        playlist1.printReport();
        playlist2.printReport();


        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();

        song1.like();
        song2.like();
        song2.like();
        song3.like();
        song4.like();

        System.out.println("\n");
        playlist1.printReport();
        playlist2.printReport();


        System.out.println("\nShared song plays:");
        System.out.println(playlist1.get(2).getPlays());
        System.out.println(playlist2.get(0).getPlays());


        System.out.println("\n Most played:");
        System.out.println(playlist1.mostPlayed());

        System.out.println("\nAfter move up");
        playlist1.moveUp(2);
        playlist1.printReport();

        System.out.println("\nRemoved song:");
        System.out.println(playlist1.remove(2));
        playlist1.printReport();

        System.out.println("\ngetSongs() returns copy:");
        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        System.out.println("Copy: " + copy[0]);
        System.out.println("Original: " + playlist1.get(0));
    }
}
