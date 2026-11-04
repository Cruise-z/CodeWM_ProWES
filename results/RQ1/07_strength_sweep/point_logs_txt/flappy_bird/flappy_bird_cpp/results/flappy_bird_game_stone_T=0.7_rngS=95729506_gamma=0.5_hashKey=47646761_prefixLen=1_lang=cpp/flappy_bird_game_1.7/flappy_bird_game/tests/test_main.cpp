#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can instantiate the core classes
    Bird bird;
    Pipe pipe;
    Score score;
    Game game;
    
    // Test that basic methods can be called without crashing
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
    
    // Test that the game can be run (this will not fully execute the game loop
    // but will verify the basic structure works)
    // Note: This test doesn't actually run the full game loop since that would 
    // require more complex mocking or integration testing
}

// Test one small core rule - score calculation
TEST(ScoreTest, BasicScoring) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score and verify it changes
    score.update();
    EXPECT_EQ(score.getScore(), 1);
    
    // Update again and verify it increments properly
    score.update();
    EXPECT_EQ(score.getScore(), 2);
}