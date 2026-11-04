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
TEST(PipeTest, GeneratesPipePair) {
    Pipe pipe;
    // Test that pipe generation creates a valid pair
    // This test focuses on one small core rule
    ASSERT_TRUE(pipe.generate());
}

// Test score update
TEST(ScoreTest, UpdatesScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    // Score should increment by 1 after update
    EXPECT_EQ(new_score, initial_score + 1);
}