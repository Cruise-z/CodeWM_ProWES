#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that the object can be created and run without throwing exceptions
    // The actual game loop logic is tested in other components
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    
    // Simulate a flap
    bird.flap();
    
    // After flap, position should increase (assuming gravity pulls down)
    float new_position = bird.getPosition();
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 200.0f); // Initialize with some x,y positions
    
    float initial_x = pipe.getX();
    
    // Move the pipe
    pipe.move();
    
    // After moving, x position should decrease (pipes move left)
    float new_x = pipe.getX();
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update functionality
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    
    // Update the score
    score.update();
    
    // Score should have increased
    int new_score = score.getScore();
    EXPECT_GT(new_score, initial_score);
}