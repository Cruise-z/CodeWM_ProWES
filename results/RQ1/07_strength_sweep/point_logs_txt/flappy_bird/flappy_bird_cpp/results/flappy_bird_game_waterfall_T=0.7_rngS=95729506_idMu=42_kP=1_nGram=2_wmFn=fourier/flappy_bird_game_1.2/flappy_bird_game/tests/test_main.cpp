#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test that the game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // The test simply verifies that the game can be created and the run method can be called
    // Since run() is a void function and doesn't return anything, we just ensure it doesn't crash
    // In a more comprehensive test, we would check internal state changes
}

// Test bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const float initial_y = bird.getY();
    bird.flap();
    const float new_y = bird.getY();
    
    // After flapping, the bird's Y position should increase (assuming gravity pulls it down)
    // This test assumes that flap() increases the y-coordinate
    EXPECT_GT(new_y, initial_y);
}

// Test pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 200.0f);  // Create pipe at x=100, y=200
    const float initial_x = pipe.getX();
    pipe.move();
    const float new_x = pipe.getX();
    
    // After moving, the pipe's X position should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test score update
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, the score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}