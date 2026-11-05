#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test that the game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run
    // The actual game loop is tested through integration testing
    EXPECT_NO_THROW(game.run());
}

// Test bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_y = bird.getY();
    bird.flap();
    float new_y = bird.getY();
    // After flap, y position should decrease (bird moves up)
    EXPECT_LT(new_y, initial_y);
}

// Test pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100, 50);  // Initial x position 100, height 50
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    // After moving, x position should decrease
    EXPECT_LT(new_x, initial_x);
}

// Test score update functionality
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    // After updating, score should increase
    EXPECT_GT(new_score, initial_score);
}