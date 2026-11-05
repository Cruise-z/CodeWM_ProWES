#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects
TEST(GameTest, CanCreateGame) {
    Game game;
    // Just checking that we can instantiate the game without issues
    EXPECT_TRUE(true);
}

// Test one small core rule - bird flap functionality
TEST(BirdTest, BirdFlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flap, position should increase (simplified assumption)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe(100.0f, 200.0f); // x, y coordinates
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    
    // After moving, x coordinate should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdatesWhenPipePassed) {
    Score score;
    int initial_score = score.getScore();
    score.update(); // Simulate passing a pipe
    int new_score = score.getScore();
    
    // Score should increment by 1 when updated
    EXPECT_EQ(new_score, initial_score + 1);
}