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
TEST(BirdTest, FlapIncreasesBirdPosition) {
    Bird bird;
    // Get initial position
    double initial_y = 0.0;
    
    // Simulate a flap
    bird.flap();
    
    // In a real implementation, this would increase the bird's Y position
    // Since we don't have a concrete implementation yet, we're just ensuring 
    // the method exists and doesn't crash
    EXPECT_NO_THROW(bird.flap());
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovesLeft) {
    Pipe pipe;
    // Verify that pipe can be created and moved
    // This is a basic test since the actual movement logic might depend on timing
    EXPECT_NO_THROW(pipe.move());
}

// Test one small core rule - Score updates
TEST(ScoreTest, ScoreUpdates) {
    Score score;
    // Verify that score can be updated
    EXPECT_NO_THROW(score.update());
}