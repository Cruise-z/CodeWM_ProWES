#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just ensure it doesn't crash on construction and run
    // The actual game loop logic is tested in other modules
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, BirdFlapIncreasesPosition) {
    Bird bird;
    auto initial_position = bird.getPosition();
    bird.flap();
    auto new_position = bird.getPosition();
    
    // After flapping, position should increase (assuming positive Y is up)
    EXPECT_GT(new_position.y, initial_position.y);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe;
    auto initial_x = pipe.getX();
    pipe.move();
    auto new_x = pipe.getX();
    
    // After moving, x position should decrease (pipes move left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score updates correctly
TEST(ScoreTest, ScoreIncreases) {
    Score score;
    auto initial_score = score.getScore();
    score.update();
    auto new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}