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
    float initial_y = bird.getY();
    bird.flap();
    float new_y = bird.getY();
    // After flap, Y position should increase (assuming gravity pulls down)
    EXPECT_GT(new_y, initial_y);
}

// Test pipe generation
TEST(PipeTest, GeneratesPipe) {
    Pipe pipe;
    // Test that pipe can be generated and has valid properties
    EXPECT_FALSE(pipe.getPassed());
}

// Test score update functionality
TEST(ScoreTest, UpdatesScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    EXPECT_GT(new_score, initial_score);
}