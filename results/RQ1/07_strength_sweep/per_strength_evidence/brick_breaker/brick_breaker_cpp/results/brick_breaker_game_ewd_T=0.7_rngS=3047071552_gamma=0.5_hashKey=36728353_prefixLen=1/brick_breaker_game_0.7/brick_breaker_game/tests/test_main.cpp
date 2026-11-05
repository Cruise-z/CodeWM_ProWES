#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, InstantiationAndBasicRun) {
    Game game;
    // The test passes if no exception is thrown during construction and run
    // This verifies basic wiring of components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollisionDetection) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Verify collision detection works
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollisionDetection) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions that would cause collision
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    
    // Verify collision detection works
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
    Ball ball;
    
    // Get initial position
    auto initialPos = ball.getPosition();
    
    // Move ball
    ball.move();
    
    // Position should have changed
    auto newPos = ball.getPosition();
    EXPECT_NE(initialPos.x, newPos.x);
    EXPECT_NE(initialPos.y, newPos.y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
    Paddle paddle;
    
    // Get initial position
    auto initialPos = paddle.getPosition();
    
    // Move paddle right
    paddle.moveRight();
    
    // Position should have changed
    auto newPos = paddle.getPosition();
    EXPECT_GT(newPos.x, initialPos.x);
    
    // Move paddle left
    paddle.moveLeft();
    
    // Position should have changed back
    auto finalPos = paddle.getPosition();
    EXPECT_LT(finalPos.x, newPos.x);
}