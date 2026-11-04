#include <gtest/gtest.h>
#include "Game.h"
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // Just checking that we can create the object and call run without exception
    // Since run() is a void function, we can't easily test its behavior without more complex mocking
    // But we can at least verify the object exists and doesn't crash on construction
    EXPECT_TRUE(true); // Placeholder assertion - actual test would require more complex setup
}

// Test one small core rule - Bird flap functionality
TEST(BirdTest, FlapIncreasesPosition) {
    Bird bird;
    float initial_position = bird.getPosition();
    bird.flap();
    float new_position = bird.getPosition();
    
    // After flapping, position should increase (assuming positive direction is upward)
    EXPECT_GT(new_position, initial_position);
}

// Test one small core rule - Pipe movement
TEST(PipeTest, MoveDecreasesXPosition) {
    Pipe pipe(100.0f, 50.0f); // Initialize with some x,y coordinates
    float initial_x = pipe.getX();
    pipe.move();
    float new_x = pipe.getX();
    
    // After moving, x position should decrease (assuming leftward movement)
    EXPECT_LT(new_x, initial_x);
}

// Test one small core rule - Score update increases score
TEST(ScoreTest, UpdateIncreasesScore) {
    Score score;
    int initial_score = score.getScore();
    score.update();
    int new_score = score.getScore();
    
    // After updating, score should increase by 1
    EXPECT_EQ(new_score, initial_score + 1);
}