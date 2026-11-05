#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just verify that the constructor works and run doesn't crash
    // Since run() is a void function, we can't directly test its return value
    // But we can at least make sure it executes without throwing exceptions
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    double initial_position = bird.getPosition();
    
    // Call flap and check position changed
    bird.flap();
    double new_position = bird.getPosition();
    
    // Position should increase after flap
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0, 50.0, 20.0);  // x, y, gap
    
    double initial_x = pipe.getX();
    pipe.move();
    double new_x = pipe.getX();
    
    // X position should decrease (moving left)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    
    // Call update and check score increased
    score.update();
    int new_score = score.getScore();
    
    // Score should increase after update
    EXPECT_GT(new_score, initial_score);
}