class TVShow {
    // Attribute
    String name;
    double rating;
    int episodeLength;
    int numberOfEpisodes;

    // Constructor (Initialise the attributes of the class)
    TVShow(String name, double rating, int episodeLength, int numberOfEpisodes) {
        this.name = name;
        this.rating = rating;
        this.episodeLength = episodeLength;
        this.numberOfEpisodes = numberOfEpisodes;
    }

    // Method
    void showOne() {
        System.out.println("Name: " + this.name);
        System.out.println("Rating: " + this.rating);
        System.out.println("Episode Length: " + this.episodeLength);
        System.out.println("Number of Episodes: " + this.numberOfEpisodes);
    }

    public String toString() {
        return this.name + " --> " + "rating: " + this.rating + ", episode length(minutes): " + this.episodeLength
                + ", # episode: " + this.numberOfEpisodes;

    }

    public class Car {
        public static void main(String[] args) {
            TVShow breakingBad = new TVShow("Breaking Bad", 9.5, 47, 62);
            TVShow gameOfThrones = new TVShow("Game of Thrones", 9.3, 57, 73);
            TVShow clarksonsFarm = new TVShow("Clarksons Farm", 8.9, 60, 12);
            System.out.println(breakingBad);
            System.out.println(gameOfThrones);
            System.out.println(clarksonsFarm);
        }
    }
}

// Now return to the TVShow class and implement a method
// totalPlaytimeInMinutes() that returns an integer representing the total
// playtime of the tv show.