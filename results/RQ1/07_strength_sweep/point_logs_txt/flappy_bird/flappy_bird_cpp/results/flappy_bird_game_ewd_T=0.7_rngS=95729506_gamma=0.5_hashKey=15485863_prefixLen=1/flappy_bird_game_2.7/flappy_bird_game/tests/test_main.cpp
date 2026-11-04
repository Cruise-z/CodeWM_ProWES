#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring
TEST(GameTest, GameInitialization) {
    Game game;
    // Just check that we can create the game object
    EXPECT_TRUE(true);
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, BirdFlap) {
    Bird bird;
    // Initial position should be at origin
    EXPECT_EQ(bird.GetPosition(), 0);
    
    // After flap, bird should move up
    bird.flap();
    EXPECT_GT(bird.GetPosition(), 0);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, PipeMovement) {
    Pipe pipe(100, 200); // x = 100, y = 200
    
    // Initial position
    EXPECT_EQ(pipe.GetX(), 100);
    
    // Move the pipe
    pipe.move();
    EXPECT_EQ(pipe.GetX(), 99); // Should have moved left by 1
}

// Test one small core rule - Score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.GetValue(), 0);
    
    // Update score
    score.update();
    EXPECT_EQ(score.GetValue(), 1);
}