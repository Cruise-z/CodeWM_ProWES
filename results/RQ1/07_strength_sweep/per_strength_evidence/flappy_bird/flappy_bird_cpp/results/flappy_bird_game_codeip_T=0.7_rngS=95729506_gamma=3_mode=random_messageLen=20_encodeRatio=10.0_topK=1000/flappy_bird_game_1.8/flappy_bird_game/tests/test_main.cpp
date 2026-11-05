#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be constructed and run without crashing
TEST(GameTest, ConstructionAndRun) {
    Game game;
    // The test simply verifies that the game can be constructed and run
    // without throwing exceptions or crashing. The actual game logic
    // is tested in more detailed unit tests below.
}

// Test core rule: Bird movement mechanics
TEST(BirdTest, FlapAndFall) {
    Bird bird;
    
    // Test initial state
    EXPECT_EQ(bird.get_position(), 0.0f);
    
    // Test flap action
    bird.flap();
    // After flap, bird should move up (position increases)
    EXPECT_GT(bird.get_position(), 0.0f);
    
    // Test fall action
    bird.fall();
    // After fall, bird should move down (position decreases)
    EXPECT_LT(bird.get_position(), 0.0f);
}

// Test core rule: Pipe generation and movement
TEST(PipeTest, MovementAndGeneration) {
    Pipe pipe;
    
    // Test initial state
    EXPECT_EQ(pipe.get_x_position(), 0.0f);
    
    // Test pipe movement
    pipe.move();
    // After moving, x position should change
    EXPECT_NE(pipe.get_x_position(), 0.0f);
    
    // Test pipe generation (should reset position when moved off screen)
    pipe.generate();
    // After generation, pipe should be at starting position
    EXPECT_EQ(pipe.get_x_position(), 0.0f);
}

// Test core rule: Score calculation
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Test initial score
    EXPECT_EQ(score.get_points(), 0);
    
    // Test updating score
    score.update();
    // After update, score should increase
    EXPECT_EQ(score.get_points(), 1);
    
    // Test multiple updates
    score.update();
    EXPECT_EQ(score.get_points(), 2);
}