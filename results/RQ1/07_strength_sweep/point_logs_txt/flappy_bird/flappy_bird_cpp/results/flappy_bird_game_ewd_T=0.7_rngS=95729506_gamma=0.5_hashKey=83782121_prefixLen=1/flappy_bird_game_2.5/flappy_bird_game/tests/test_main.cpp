#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // Just checking that we can create the object and call run without exceptions
    // Since run() is a void function, we can't easily test its behavior without
    // more complex mocking or integration testing
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    const double initial_position = bird.getPosition();
    bird.flap();
    const double new_position = bird.getPosition();
    
    // After flapping, position should change (assuming gravity affects it later)
    // For this simple test, we're just verifying the method exists and can be called
    EXPECT_NE(initial_position, new_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveFunctionExists) {
    Pipe pipe;
    // Just verify the method exists and can be called
    EXPECT_NO_THROW(pipe.move());
}

// Test one small core rule - Score update functionality
TEST(ScoreTest, UpdateFunctionExists) {
    Score score;
    // Just verify the method exists and can be called
    EXPECT_NO_THROW(score.update());
}