#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just verify that the constructor works and run doesn't crash
    // Since run() is a void function, we can't directly test its return value
    // But we can at least make sure it executes without throwing exceptions
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const float initial_y = bird.getY();
    bird.flap();
    const float new_y = bird.getY();
    
    // After flapping, the bird's Y position should decrease (upward movement)
    EXPECT_LT(new_y, initial_y);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 0.0f, 0.0f);  // x=100, y=0, gap=0
    const float initial_x = pipe.getX();
    pipe.move();
    const float new_x = pipe.getX();
    
    // After moving, the pipe's X position should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.getScore();
    score.update();
    const int new_score = score.getScore();
    
    // After updating, the score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}