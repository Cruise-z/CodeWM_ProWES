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
    // Test that the bird can flap
    Bird bird;
    
    // Initial position should be at origin (0, 0)
    EXPECT_EQ(bird.getPositionX(), 0);
    EXPECT_EQ(bird.getPositionY(), 0);
    
    // After flapping, position should change
    bird.flap();
    // We don't know exact position after flap, just that it's not at origin
    EXPECT_NE(bird.getPositionX(), 0);
    EXPECT_NE(bird.getPositionY(), 0);
}

// Test one small core rule: Pipe movement
TEST(PipeTest, PipeMovement) {
    // Test that pipes can move
    Pipe pipe;
    
    // Initial state check
    EXPECT_TRUE(pipe.isActive());
    
    // Move pipe
    pipe.move();
    
    // After moving, pipe should still be active
    EXPECT_TRUE(pipe.isActive());
}

// Test one small core rule: Score update
TEST(ScoreTest, ScoreUpdate) {
    // Test that score can be updated
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update();
    
    // After updating, score should be incremented
    EXPECT_EQ(score.getScore(), 1);
}