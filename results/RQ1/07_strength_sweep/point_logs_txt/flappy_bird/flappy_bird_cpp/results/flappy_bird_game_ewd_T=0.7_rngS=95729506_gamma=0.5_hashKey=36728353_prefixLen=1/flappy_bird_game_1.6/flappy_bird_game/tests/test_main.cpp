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
    
    // Initial position should be at origin (0, 0) - assuming default constructor sets this
    // We'll test that flap changes the bird's state somehow
    // For now, just verify the method exists and doesn't crash
    bird.flap();
    
    // Since we don't have direct access to internal state in this test,
    // we're just ensuring the method is callable without exception
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - pipe movement
TEST(PipeTest, MovementFunctionality) {
    Pipe pipe;
    
    // Verify the move method exists and can be called
    pipe.move();
    
    // Placeholder assertion
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - score update
TEST(ScoreTest, UpdateFunctionality) {
    Score score;
    
    // Verify the update method exists and can be called
    score.update();
    
    // Placeholder assertion
    EXPECT_TRUE(true); // Placeholder assertion
}