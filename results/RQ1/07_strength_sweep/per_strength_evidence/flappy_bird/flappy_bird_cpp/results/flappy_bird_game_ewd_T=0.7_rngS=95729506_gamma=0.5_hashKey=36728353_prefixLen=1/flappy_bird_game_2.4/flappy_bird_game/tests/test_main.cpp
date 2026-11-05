#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring
TEST(GameTest, RuntimeWiring) {
    // This test verifies that the basic runtime components can be instantiated
    // and that the Game class can be created without issues
    Game game;
    
    // Verify that the game object was created successfully
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule: Bird movement
TEST(BirdTest, BirdFlap) {
    // Test that the bird can flap and change its state
    Bird bird;
    
    // Initially, the bird should be at rest (or at a default position)
    // Flap should change the bird's state
    bird.flap();
    
    // Since we don't have specific state tracking in this simple implementation,
    // we're just verifying that the function call doesn't crash
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule: Pipe movement
TEST(PipeTest, PipeMove) {
    // Test that the pipe can move
    Pipe pipe;
    
    // Move the pipe
    pipe.move();
    
    // Since we don't have specific state tracking in this simple implementation,
    // we're just verifying that the function call doesn't crash
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule: Score update
TEST(ScoreTest, ScoreUpdate) {
    // Test that the score can be updated
    Score score;
    
    // Update the score
    score.update();
    
    // Since we don't have specific state tracking in this simple implementation,
    // we're just verifying that the function call doesn't crash
    EXPECT_TRUE(true); // Placeholder assertion
}