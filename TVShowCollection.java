class TVShowCollection {
    TVShow[] myShows;

    TVShowCollection() {
        this.myShows = new TVShow[3];
    }

    public String toString() {
        // Note that this method must return a single string. We have a bit
        // of a problem because we've got an array of TVShows. We want to
        // combine the output of all the shows into a single String value.
        // We need to build up such a String starting from the empty String
        // "". Study carefully the following snippet:

        String s = "";
        for (TVShow show : this.myShows) {
            // The '\n' is a special character that pushes output to the
            // next line, as if you've pressed the Enter key.
            s += " - " + show.toString() + "\n";
        }
        return s;
    }
}

class TVTest {
    public static void main(String[] args) {
        TVShow breakingBad = new TVShow("Breaking Bad", 9.5, 47, 62);
        TVShow gameOfThrones = new TVShow("Game Of Thrones", 9.3, 57, 73);
        TVShow clarksonsFarm = new TVShow("Clarkson's Farm", 9.0, 45, 16);

        TVShowCollection collection = new TVShowCollection();
        collection.myShows[0] = breakingBad;
        collection.myShows[1] = gameOfThrones;
        collection.myShows[2] = clarksonsFarm;

        System.out.println(collection);
    }
}