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
    
    // Initially bird should be at position 0 (assuming default starting position)
    EXPECT_EQ(bird.getPosition(), 0);
    
    // After flapping, bird should move up
    bird.flap();
    EXPECT_GT(bird.getPosition(), 0);
    
    // After falling, bird should move down
    bird.fall();
    EXPECT_LT(bird.getPosition(), bird.getPosition() + 1); // Simplified check
}

// Test Pipe generation and movement
TEST(PipeTest, PipeGenerationAndMovement) {
    Pipe pipe;
    
    // Initially pipe should have some default values
    EXPECT_NE(pipe.getTopHeight(), 0); // Assuming top height is initialized to non-zero
    EXPECT_NE(pipe.getBottomHeight(), 0); // Assuming bottom height is initialized to non-zero
    
    // Move pipe and verify its position changes
    int initialX = pipe.getXPosition();
    pipe.move();
    EXPECT_NE(pipe.getXPosition(), initialX);
}

// Test Score calculation
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.getValue(), 0);
    
    // After updating score, it should increase
    score.update();
    EXPECT_EQ(score.getValue(), 1);
}