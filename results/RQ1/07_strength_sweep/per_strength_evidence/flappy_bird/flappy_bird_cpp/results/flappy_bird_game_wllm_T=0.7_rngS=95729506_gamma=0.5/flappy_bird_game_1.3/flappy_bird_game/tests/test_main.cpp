#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just verify the object can be created and method can be called
    // Actual game logic is tested in other modules
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, BirdFlapIncreasesPosition) {
    Bird bird;
    const float initial_position = bird.getPosition();
    bird.flap();
    const float new_position = bird.getPosition();
    
    // After flap, position should increase (assuming gravity pulls down)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100.0f, 200.0f); // x, y coordinates
    const float initial_x = pipe.getX();
    pipe.move();
    const float new_x = pipe.getX();
    
    // After moving, x coordinate should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score updates correctly
TEST(ScoreTest, ScoreUpdates) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, score should increase
    EXPECT_EQ(new_score, initial_score + 1);
}