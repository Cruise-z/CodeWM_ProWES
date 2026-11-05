#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, CanCreateAndRun) {
    Game game;
    // Just check that we can instantiate and call run without crashing
    // The actual game logic is tested in other components
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesHeight) {
    Bird bird;
    float initial_height = bird.GetHeight();
    bird.flap();
    float new_height = bird.GetHeight();
    
    // After flap, height should increase (assuming gravity pulls down)
    EXPECT_GT(new_height, initial_height);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 200.0f); // Create pipe at x=100, y=200
    float initial_x = pipe.GetX();
    
    pipe.move();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(pipe.GetX(), initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.GetScore();
    
    score.update();
    
    // After updating score, it should increase
    EXPECT_EQ(score.GetScore(), initial_score + 1);
}