#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create objects and call methods
TEST(GameTest, BasicRuntimeWiring) {
    // Test that we can instantiate the core classes
    Bird bird;
    Pipe pipe;
    Score score;
    Game game;
    
    // Test basic method calls don't crash
    bird.flap();
    bird.fall();
    pipe.move();
    pipe.generate();
    score.update();
    
    // Test that game can be instantiated and run without crashing
    // Note: This test doesn't actually run the full game loop,
    // just verifies the basic setup works
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - bird falling physics
TEST(BirdTest, FallingPhysics) {
    Bird bird;
    
    // Initial state check
    EXPECT_EQ(bird.get_position(), 0);
    
    // Simulate falling
    bird.fall();
    EXPECT_EQ(bird.get_position(), -1);
    
    bird.fall();
    EXPECT_EQ(bird.get_position(), -2);
}

// Test one small core rule - pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe;
    
    // Initial state check
    EXPECT_EQ(pipe.get_x_position(), 100);
    
    // Move pipe
    pipe.move();
    EXPECT_EQ(pipe.get_x_position(), 99);
    
    pipe.move();
    EXPECT_EQ(pipe.get_x_position(), 98);
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial state check
    EXPECT_EQ(score.get_value(), 0);
    
    // Update score
    score.update();
    EXPECT_EQ(score.get_value(), 1);
    
    score.update();
    EXPECT_EQ(score.get_value(), 2);
}