#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run() without exception
    // The actual game logic is tested in other components
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flapping, position should increase (assuming gravity pulls down)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100.0f, 200.0f); // Create pipe at x=100, y=200
    float initial_x = pipe.getX();
    
    // Move the pipe
    pipe.move();
    
    // Position should decrease (moving left)
    EXPECT_LT(pipe.getX(), initial_x);
}

// Test one small core rule - Score updates when pipe passed
TEST(ScoreTest, ScoreIncrementsWhenPipePassed) {
    Score score;
    int initial_score = score.getScore();
    
    // Simulate passing a pipe
    score.update();
    
    // Score should increment
    EXPECT_EQ(score.getScore(), initial_score + 1);
}