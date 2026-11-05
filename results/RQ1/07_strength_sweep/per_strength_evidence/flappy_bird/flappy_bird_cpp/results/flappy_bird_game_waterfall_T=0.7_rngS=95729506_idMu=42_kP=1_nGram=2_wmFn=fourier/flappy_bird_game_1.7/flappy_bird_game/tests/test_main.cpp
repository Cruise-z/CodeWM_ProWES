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

// Test bird fall functionality
TEST(BirdTest, FallDecreasesPosition) {
    Bird bird;
    float initial_y = bird.getY();
    bird.fall();
    float new_y = bird.getY();
    // After fall, y position should increase (bird moves down)
    EXPECT_GT(new_y, initial_y);
}

// Test pipe movement
TEST(PipeTest, MoveUpdatesPosition) {
    Pipe pipe(100, 200);  // x, top_height
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    // After move, x position should decrease (pipe moves left)
    EXPECT_LT(new_x, initial_x);
}

// Test pipe generation creates valid pipes
TEST(PipeTest, GenerateCreatesValidPipe) {
    Pipe pipe = Pipe::generate(300);  // screen width = 300
    // Check that pipe is within reasonable bounds
    EXPECT_GT(pipe.getX(), 0);
    EXPECT_LT(pipe.getX(), 300);
    EXPECT_GT(pipe.getTopHeight(), 0);
    EXPECT_LT(pipe.getTopHeight(), 300);
}

// Test score update increments correctly
TEST(ScoreTest, UpdateIncrementsScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    EXPECT_EQ(new_score, initial_score + 1);
}