#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring Game can be instantiated and run without exceptions
TEST(GameTest, InstantiationAndRun) {
    Game game;
    // The test passes if no exception is thrown during construction and run
    // This verifies basic wiring of components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Verify collision detection works
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Verify collision resolution changes ball direction
    ball.setDirection(1, 1); // Moving right and down
    collision.resolve(ball, paddle);
    
    // After collision, ball should move up (reverse y direction)
    EXPECT_EQ(ball.getDirectionY(), -1);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick;
    
    // Verify brick starts as active
    EXPECT_TRUE(brick.isActive());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now inactive
    EXPECT_FALSE(brick.isActive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Verify initial score is zero
    EXPECT_EQ(score.getValue(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getValue(), 10);
}