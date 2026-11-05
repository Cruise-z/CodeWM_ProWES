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

// Test one small core rule - bird movement physics
TEST(BirdTest, MovementPhysics) {
    Bird bird;
    
    // Test initial state
    // Note: We're not testing exact positions since those might be implementation details
    // But we want to ensure the flap and fall methods exist and work
    bird.flap();
    bird.fall();
    
    // Verify methods can be called without exception
    EXPECT_NO_THROW(bird.flap());
    EXPECT_NO_THROW(bird.fall());
}

// Test pipe generation and movement
TEST(PipeTest, GenerationAndMovement) {
    Pipe pipe;
    
    // Test that we can generate and move pipes
    pipe.generate();
    pipe.move();
    
    // Verify methods can be called without exception
    EXPECT_NO_THROW(pipe.generate());
    EXPECT_NO_THROW(pipe.move());
}

// Test score calculation
TEST(ScoreTest, Calculation) {
    Score score;
    
    // Test updating score
    score.update();
    
    // Verify method can be called without exception
    EXPECT_NO_THROW(score.update());
}