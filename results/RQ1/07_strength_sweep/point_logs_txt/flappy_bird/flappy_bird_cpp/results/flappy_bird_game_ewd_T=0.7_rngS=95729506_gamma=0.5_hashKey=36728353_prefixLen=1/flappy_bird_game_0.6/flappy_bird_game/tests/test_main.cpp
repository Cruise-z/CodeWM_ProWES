#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // The test simply ensures no crash occurs during construction and run
    // Since run() is a void function, we just verify it doesn't throw
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, BirdFlapIncreasesPosition) {
    Bird bird;
    // Store initial position
    const float initial_position = bird.getPosition();
    
    // Perform flap action
    bird.flap();
    
    // After flap, position should increase (assuming gravity pulls down)
    // We're testing the rule that flap increases y-position
    EXPECT_GT(bird.getPosition(), initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe;
    
    // Get initial position
    const float initial_x = pipe.getX();
    
    // Move pipe
    pipe.move();
    
    // Position should decrease (pipes move left)
    EXPECT_LT(pipe.getX(), initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Get initial score
    const int initial_score = score.getScore();
    
    // Update score
    score.update();
    
    // Score should increase by 1
    EXPECT_EQ(score.getScore(), initial_score + 1);
}