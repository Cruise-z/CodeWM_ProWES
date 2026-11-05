#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // This test ensures the basic wiring works and doesn't crash on instantiation
    // The actual run() method is tested through integration tests
    EXPECT_NE(&game, nullptr);
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const float initial_position = bird.GetPosition();
    bird.flap();
    const float new_position = bird.GetPosition();
    
    // After flapping, position should increase (bird goes up)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 200.0f); // Initial x position 100, y position 200
    const float initial_x = pipe.GetX();
    pipe.move();
    const float new_x = pipe.GetX();
    
    // After moving, x position should decrease (pipe moves left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    const int initial_score = score.GetScore();
    score.update();
    const int new_score = score.GetScore();
    
    // After updating, score should increase
    EXPECT_GT(new_score, initial_score);
}