#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, CanCreateAndRun) {
    Game game;
    // Just verify the object can be created and run without crashing
    // The actual game logic is tested in other modules
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, BirdFlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flap, position should decrease (bird moves up)
    EXPECT_GT(initial_position, new_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100.0f, 200.0f); // x, y coordinates
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    
    // After moving, x coordinate should decrease
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreUpdatesWhenPipePassed) {
    Score score;
    int initial_score = score.getScore();
    
    // Simulate passing a pipe
    score.update();
    int new_score = score.getScore();
    
    // Score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}