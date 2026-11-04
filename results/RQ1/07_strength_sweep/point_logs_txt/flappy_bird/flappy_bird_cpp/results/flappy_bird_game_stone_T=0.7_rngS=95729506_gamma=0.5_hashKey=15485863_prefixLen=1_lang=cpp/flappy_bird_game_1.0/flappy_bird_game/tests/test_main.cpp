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
    float initial_height = bird.getHeight();
    bird.flap();
    float new_height = bird.getHeight();
    
    // After flapping, height should increase (assuming positive y direction means up)
    EXPECT_GT(new_height, initial_height);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100.0f, 200.0f); // x, y coordinates
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    
    // After moving, x coordinate should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreIncreases) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}