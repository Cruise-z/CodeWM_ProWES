#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test that the game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run()
    // The actual implementation of run() should be tested in integration tests
    EXPECT_NO_THROW(game.run());
}

// Test bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_y = bird.getY();
    bird.flap();
    float new_y = bird.getY();
    // After flap, Y position should increase (assuming Y increases upwards)
    EXPECT_GT(new_y, initial_y);
}

// Test pipe movement
TEST(PipeTest, MoveReducesXPosition) {
    Pipe pipe;
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    // After moving, X position should decrease (pipes move left)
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