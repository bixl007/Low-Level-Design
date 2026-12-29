// D in SOLID: DIP - Dependency Inversion Principle
//
// What:    Depend on interfaces, not on concrete classes.
// Why:     You can swap one class for another without changing the code that uses it.
// Spot it: A main class creates its helper classes itself, using new.
// Fix:     Create an interface, and pass the object in through the constructor.
//
// Interview definition: high-level and low-level modules should both depend on
// abstractions. Abstractions should not depend on details.

// BAD EXAMPLE: no common interface, so main() must know every class and its methods.
class TrendingRecommendation {
    public void recommend() {
        System.out.println("Recommending products...");
    }
}

class GenreRecommendation {
    public void recommend() {
        System.out.println("Recommending products based on genre...");
    }
}

class RecentRecommendation {
    public void recentRecommend() {
        System.out.println("Recommending recently viewed products...");
    }
}

// GOOD EXAMPLE: all recommendations share one interface.
interface RecommendationStrategy {
    void recommend();
}

class NewTrendingRecommendation implements RecommendationStrategy {
    @Override
    public void recommend() {
        System.out.println("Recommending products...");
    }
}

class NewGenreRecommendation implements RecommendationStrategy {
    @Override
    public void recommend() {
        System.out.println("Recommending products based on genre...");
    }
}

class NewRecentRecommendation implements RecommendationStrategy {
    @Override
    public void recommend() {
        System.out.println("Recommending recently viewed products...");
    }
}

// This class knows only the interface. It does not know which recommendation it gets.
class RecommendationService {
    private RecommendationStrategy recommendationStrategy;

    public RecommendationService(RecommendationStrategy recommendationStrategy) {
        this.recommendationStrategy = recommendationStrategy;
    }

    public void recommend() {
        recommendationStrategy.recommend();
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        TrendingRecommendation trendingRecommendation = new TrendingRecommendation();
        trendingRecommendation.recommend(); 
        GenreRecommendation genreRecommendation = new GenreRecommendation();
        genreRecommendation.recommend();
        RecentRecommendation recentRecommendation = new RecentRecommendation();
        recentRecommendation.recentRecommend();

        // Good example: to switch, pass a different object here. Nothing else changes.
        RecommendationService recommendationService = new RecommendationService(new NewTrendingRecommendation());
        recommendationService.recommend();
    }    
}
