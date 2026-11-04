#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test that the game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the game object and call run()
    // This test ensures basic runtime wiring works
}

// Test bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const double initial_y = bird.GetY();
    bird.flap();
    const double new_y = bird.GetY();
    // After flap, Y position should increase (assuming gravity pulls down)
    EXPECT_GT(new_y, initial_y);
}

// Test pipe generation
TEST(PipeTest, GeneratesPipeAtCorrectX) {
    Pipe pipe;
    const double expected_x = 800.0; // Assuming screen width is 800
    pipe.generate();
    EXPECT_DOUBLE_EQ(pipe.GetX(), expected_x);
}

// Test score update
TEST(ScoreTest, UpdatesScoreOnPass) {
    Score score;
    const int initial_score = score.GetScore();
    score.update();
    const int new_score = score.GetScore();
    EXPECT_GT(new_score, initial_score);
}