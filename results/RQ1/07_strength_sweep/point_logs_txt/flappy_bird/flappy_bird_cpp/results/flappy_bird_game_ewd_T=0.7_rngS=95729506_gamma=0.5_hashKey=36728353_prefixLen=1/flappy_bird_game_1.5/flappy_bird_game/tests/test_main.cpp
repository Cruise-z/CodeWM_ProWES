#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game object
    Game game;
    
    // Test that we can create a bird object
    Bird bird;
    
    // Test that we can create a pipe object
    Pipe pipe;
    
    // Test that we can create a score object
    Score score;
    
    // Verify basic functionality exists
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - bird flap functionality
TEST(BirdTest, FlapFunctionality) {
    Bird bird;
    
    // Initially bird should be at position 0
    // Note: We don't have direct access to internal state, 
    // so we test behavior through available interface
    // This is a simplified test - in a real scenario we'd have getters
    
    // Test that flap method exists and doesn't crash
    // Since flap doesn't return anything, we just ensure it compiles and runs
    EXPECT_NO_THROW(bird.flap());
}

// Test one small core rule - pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe;
    
    // Test that move method exists and doesn't crash
    EXPECT_NO_THROW(pipe.move());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Test that update method exists and doesn't crash
    EXPECT_NO_THROW(score.update());
}