import java.util.Scanner;

class Movie {
    String title;
    String director;
    String producer;
    String[] actors;
    int totalRating;

    Movie(String title, String director, String producer, String[] actors) {
        this.title = title;
        this.director = director;
        this.producer = producer;
        this.actors = actors;
        this.totalRating = 0;
    }

    void calculateReview() {
        Scanner sc = new Scanner(System.in);
        String[] factors = {
                "Acting (Characters & Performance)",
                "Dialogue (Storytelling & Context)",
                "Cinematography (Visual Language & Lighting, Setting, Wardrobe)",
                "Editing (Pace & Effects)",
                "Soundtrack (Sound Design & Film Score)"
        };

        int sum = 0;
        System.out.println("\nEnter star rating (0-10) for each factor:");
        for (String factor : factors) {
            System.out.print(factor + ": ");
            int rating = sc.nextInt();

            while (rating < 0 || rating > 10) {
                System.out.print("Invalid rating! Enter again (0-10): ");
                rating = sc.nextInt();
            }
            sum += rating;
        }
        this.totalRating = sum;
        sc.close();
    }
    void giveRecommendation() {
        System.out.println("\nTotal Rating: " + totalRating + "/50");

        if (totalRating < 10) {
            System.out.println("Recommendation: ❌ Not at all recommended, worst!!!");
        } else if (totalRating >= 10 && totalRating < 25) {
            System.out.println("Recommendation: 😐 Average");
        } else if (totalRating >= 25 && totalRating < 35) {
            System.out.println("Recommendation: 🙂 Watchable");
        } else if (totalRating >= 35 && totalRating < 45) {
            System.out.println("Recommendation: 👍 Recommended");
        } else {
            System.out.println("Recommendation: 🌟 Highly Recommended");
        }
    }

    void displayMovieDetails() {
        System.out.println("\n----- Movie Details -----");
        System.out.println("Title: " + title);
        System.out.println("Director: " + director);
        System.out.println("Producer: " + producer);
        System.out.print("Actors: ");
        for (String actor : actors) {
            System.out.print(actor + " ");
        }
        System.out.println();
    }
}

public class movies {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

         System.out.print("Enter movie title: ");
        String title = sc.nextLine();

        System.out.print("Enter director: ");
        String director = sc.nextLine();

        System.out.print("Enter producer: ");
        String producer = sc.nextLine();

        System.out.print("Enter number of actors: ");
        int numActors = sc.nextInt();
        sc.nextLine();

         String[] actors = new String[numActors];
        for (int i = 0; i < numActors; i++) {
            System.out.print("Enter actor " + (i + 1) + ": ");
            actors[i] = sc.nextLine();
        }

        Movie m = new Movie(title, director, producer, actors);

        m.displayMovieDetails();
        m.calculateReview();
        m.giveRecommendation();

         sc.close();
    }
}