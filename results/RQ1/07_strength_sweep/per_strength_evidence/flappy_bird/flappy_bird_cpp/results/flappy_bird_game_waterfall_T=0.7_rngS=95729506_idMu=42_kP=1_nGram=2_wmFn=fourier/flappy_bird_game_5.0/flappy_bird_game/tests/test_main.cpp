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

// Test pipe generation
TEST(PipeTest, GeneratePipeCreatesValidPipe) {
    Pipe pipe;
    // Generate a new pipe
    pipe.generate();
    // Check that pipe has valid properties
    EXPECT_NE(pipe.getX(), 0.0f);  // X position should be set
    EXPECT_NE(pipe.getHeight(), 0.0f);  // Height should be set
}

// Test score update
TEST(ScoreTest, UpdateScoreIncreasesValue) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    EXPECT_GT(new_score, initial_score);
}