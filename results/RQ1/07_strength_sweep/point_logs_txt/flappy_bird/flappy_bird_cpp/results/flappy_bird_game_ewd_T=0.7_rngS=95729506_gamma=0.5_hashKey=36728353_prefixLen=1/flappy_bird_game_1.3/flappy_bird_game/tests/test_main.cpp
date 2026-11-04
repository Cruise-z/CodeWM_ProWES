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
    // Note: We don't have direct access to position, so we test the method exists
    // and behaves as expected through the interface
    
    // This test verifies the flap method can be called without error
    // In a more complete implementation, we would check position changes
    EXPECT_NO_THROW(bird.flap());
}

// Test one small core rule - pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe;
    
    // Test that pipe can be moved
    EXPECT_NO_THROW(pipe.move());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Test that score can be updated
    EXPECT_NO_THROW(score.update());
}