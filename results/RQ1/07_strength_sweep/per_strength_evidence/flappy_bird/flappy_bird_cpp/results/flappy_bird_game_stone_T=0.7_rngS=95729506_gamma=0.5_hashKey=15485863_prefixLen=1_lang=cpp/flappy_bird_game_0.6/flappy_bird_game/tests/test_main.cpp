#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run()
    // The actual game logic is tested in other modules
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesHeight) {
    Bird bird;
    const double initial_height = bird.getHeight();
    
    // Simulate a flap
    bird.flap();
    
    // Height should increase after flap
    EXPECT_GT(bird.getHeight(), initial_height);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100, 200);  // Create pipe at x=100, y=200
    
    const double initial_x = pipe.getX();
    
    // Move pipe
    pipe.move();
    
    // X position should decrease (moving left)
    EXPECT_LT(pipe.getX(), initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreIncrements) {
    Score score;
    const int initial_score = score.getScore();
    
    // Update score
    score.update();
    
    // Score should increment
    EXPECT_EQ(score.getScore(), initial_score + 1);
}