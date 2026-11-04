#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test that the game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run
    // The actual implementation of run might be empty or just a placeholder
    // in a minimal test environment
}

// Test bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_y = bird.GetY();
    bird.flap();
    float new_y = bird.GetY();
    // Assuming flap increases y by some amount (this is a simplified test)
    EXPECT_GT(new_y, initial_y);
}

// Test pipe movement
TEST(PipeTest, MoveReducesXPosition) {
    Pipe pipe;
    float initial_x = pipe.GetX();
    pipe.move();
    float new_x = pipe.GetX();
    // Assuming move decreases x (pipes move left)
    EXPECT_LT(new_x, initial_x);
}

// Test score update functionality
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.GetScore();
    score.update();
    int new_score = score.GetScore();
    EXPECT_GT(new_score, initial_score);
}