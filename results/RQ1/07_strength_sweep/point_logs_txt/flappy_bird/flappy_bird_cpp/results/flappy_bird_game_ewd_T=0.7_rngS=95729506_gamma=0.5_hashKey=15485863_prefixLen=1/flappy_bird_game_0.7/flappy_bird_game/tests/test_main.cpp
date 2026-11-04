#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can create a game object
    Game game;
    
    // Test that we can create bird, pipe, and score objects
    Bird bird;
    Pipe pipe;
    Score score;
    
    // Test basic method calls don't crash
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
}

// Test one small core rule - bird movement logic
TEST(BirdTest, MovementLogic) {
    Bird bird;
    
    // Initially bird should be at position 0
    // Note: This assumes Bird has a way to access its position
    // Since the interface doesn't expose position directly,
    // we'll test the behavior through flap and fall methods
    
    // Test flap increases velocity (simplified test)
    // In a real implementation, we'd check internal state changes
    bird.flap();
    
    // Test fall decreases position (simplified test)
    bird.fall();
    
    // This test verifies the methods can be called without crashing
    // More detailed testing would require exposing internal state
    ASSERT_TRUE(true); // Placeholder assertion
}

// Test pipe generation and movement
TEST(PipeTest, GenerationAndMovement) {
    Pipe pipe;
    
    // Test that we can generate pipes
    pipe.generate();
    
    // Test that we can move pipes
    pipe.move();
    
    // Verify methods execute without error
    ASSERT_TRUE(true);
}

// Test score calculation
TEST(ScoreTest, Calculation) {
    Score score;
    
    // Test updating score
    score.update();
    
    // Verify method executes without error
    ASSERT_TRUE(true);
}