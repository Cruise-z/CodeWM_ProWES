#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects
TEST(GameTest, CanCreateObjects) {
    Bird bird;
    Pipe pipe;
    Score score;
    Game game;
    
    // Just verify we can instantiate these classes
    EXPECT_TRUE(true);
}

// Test one small core rule - bird flap functionality
TEST(BirdTest, FlapIncreasesHeight) {
    Bird bird;
    
    // Initial position
    const float initial_height = bird.GetHeight();
    
    // Flap should increase height
    bird.flap();
    const float new_height = bird.GetHeight();
    
    // Height should have increased (assuming flap increases by some amount)
    EXPECT_GT(new_height, initial_height);
}

// Test one small core rule - pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe;
    
    // Initial position
    const float initial_x = pipe.GetX();
    
    // Move pipe
    pipe.move();
    const float new_x = pipe.GetX();
    
    // X position should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdates) {
    Score score;
    
    // Initial score
    const int initial_score = score.GetScore();
    
    // Update score
    score.update();
    const int new_score = score.GetScore();
    
    // Score should have increased
    EXPECT_GT(new_score, initial_score);
}