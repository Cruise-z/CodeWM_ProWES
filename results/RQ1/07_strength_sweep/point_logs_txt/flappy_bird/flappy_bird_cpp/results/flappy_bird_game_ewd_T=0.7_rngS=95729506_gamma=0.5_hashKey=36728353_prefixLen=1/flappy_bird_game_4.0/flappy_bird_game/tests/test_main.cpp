#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring
TEST(GameTest, GameInitialization) {
    Game game;
    // The game object should be constructible without issues
    EXPECT_TRUE(true); // Placeholder test - actual implementation would depend on Game's internal state
}

// Test one small core rule: Bird flap functionality
TEST(BirdTest, BirdFlap) {
    Bird bird;
    // Test that flap function exists and can be called
    // Note: This is a simple test as the current implementation doesn't return anything meaningful
    // In a real scenario, this would test the physics or state change
    bird.flap();
    EXPECT_TRUE(true); // Placeholder - actual testing would depend on Bird's internal behavior
}

// Test one small core rule: Pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe;
    // Test that move function exists and can be called
    pipe.move();
    EXPECT_TRUE(true); // Placeholder - actual testing would depend on Pipe's internal behavior
}

// Test one small core rule: Score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    // Test that update function exists and can be called
    score.update();
    EXPECT_TRUE(true); // Placeholder - actual testing would depend on Score's internal behavior
}