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
    
    // Test initial state
    EXPECT_EQ(bird.get_position(), 0);
    
    // Test flap increases position
    bird.flap();
    EXPECT_EQ(bird.get_position(), 1);
    
    // Test fall decreases position
    bird.fall();
    EXPECT_EQ(bird.get_position(), 0);
}

// Test pipe generation and movement
TEST(PipeTest, GenerationAndMovement) {
    Pipe pipe;
    
    // Test initial state
    EXPECT_EQ(pipe.get_position(), 0);
    
    // Test movement
    pipe.move();
    EXPECT_EQ(pipe.get_position(), 1);
    
    // Test generation creates new pipe
    pipe.generate();
    EXPECT_EQ(pipe.get_position(), 0); // Reset after generation
}

// Test score calculation
TEST(ScoreTest, ScoreCalculation) {
    Score score;
    
    // Test initial score
    EXPECT_EQ(score.get_value(), 0);
    
    // Test update increases score
    score.update();
    EXPECT_EQ(score.get_value(), 1);
    
    score.update();
    EXPECT_EQ(score.get_value(), 2);
}