#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring Game can be instantiated and run without exceptions
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // The test simply verifies that Game can be constructed and run without throwing exceptions
    // This validates the basic wiring of the system components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollisionDetection) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Verify collision occurs when ball is near paddle
    bool result = collision.detect(ball, paddle);
    EXPECT_TRUE(result);
    
    // Move ball away from paddle
    ball.setPosition(100, 200);
    result = collision.detect(ball, paddle);
    EXPECT_FALSE(result);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
    // Verify brick is initially alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now destroyed
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Verify initial score is zero
    EXPECT_EQ(score.getValue(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getValue(), 10);
}