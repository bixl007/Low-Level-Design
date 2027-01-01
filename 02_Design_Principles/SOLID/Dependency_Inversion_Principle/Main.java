// D in SOLID: DIP - Dependency Inversion Principle
//
// What:    Depend on interfaces, not on concrete classes.
// Why:     You can swap one class for another without changing the code that uses it.
// Spot it: A main class creates its helper classes itself, using new.
// Fix:     Create an interface, and pass the object in through the constructor.
//
// Interview definition: high-level and low-level modules should both depend on
// abstractions. Abstractions should not depend on details.

// BAD EXAMPLE: the service depends directly on one concrete class.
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

// Stuck with trending. To recommend by genre, you must edit this class.
// For recent, you must also change the method call, because its method has a different name.
class RecommendationServiceBad {
    private final TrendingRecommendation trendingRecommendation = new TrendingRecommendation();

    public void recommend() {
        trendingRecommendation.recommend();
    }
}

// GOOD EXAMPLE: all recommendations share one interface, and the service depends only on that.
//
// Before: Service --> Trending
// After:  Service --> RecommendationStrategy <-- Trending   (this flip is the "inversion")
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
    private final RecommendationStrategy recommendationStrategy;

    public RecommendationService(RecommendationStrategy recommendationStrategy) {
        this.recommendationStrategy = recommendationStrategy;
    }

    public void recommend() {
        recommendationStrategy.recommend();
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example: always trending, with no way to choose another from here
        RecommendationServiceBad badService = new RecommendationServiceBad();
        badService.recommend();

        // Good example: to switch, pass a different object. RecommendationService is not edited.
        RecommendationService trendingService = new RecommendationService(new NewTrendingRecommendation());
        trendingService.recommend();

        RecommendationService genreService = new RecommendationService(new NewGenreRecommendation());
        genreService.recommend();

        RecommendationService recentService = new RecommendationService(new NewRecentRecommendation());
        recentService.recommend();
    }    
}
