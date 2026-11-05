#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // Just checking that we can create the object and call run without exceptions
    // Since run() is a void function, we're mainly ensuring no crashes occur
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - verify Bird can flap and fall
TEST(BirdTest, FlapAndFallBehavior) {
    Bird bird;
    
    // Initially bird should be at rest (no velocity)
    EXPECT_EQ(bird.getVelocity(), 0.0);
    
    // When bird flaps, it should gain upward velocity
    bird.flap();
    EXPECT_GT(bird.getVelocity(), 0.0);
    
    // After flap, bird should fall due to gravity
    bird.fall();
    EXPECT_LT(bird.getVelocity(), 0.0);
}

// Test Pipe generation and movement
TEST(PipeTest, PipeGenerationAndMovement) {
    Pipe pipe;
    
    // Initially pipe should have some default position
    EXPECT_NE(pipe.getPosition(), 0.0);
    
    // Move pipe and verify position changes
    double initialPosition = pipe.getPosition();
    pipe.move();
    EXPECT_NE(pipe.getPosition(), initialPosition);
}

// Test Score calculation
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.getValue(), 0);
    
    // Update score and verify it increases
    score.update();
    EXPECT_EQ(score.getValue(), 1);
}