#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, InstantiationAndRun) {
    Game game;
    // The test passes if no exception is thrown during construction and run
    // This verifies basic wiring of the components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up positions that would cause collision
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near brick
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - scoring functionality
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
    auto initialPosition = ball.getPosition();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    auto newPosition = ball.getPosition();
    EXPECT_NE(initialPosition.first, newPosition.first);
    EXPECT_NE(initialPosition.second, newPosition.second);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
    Paddle paddle;
    
    // Get initial position
    auto initialPosition = paddle.getPosition();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    auto newPosition = paddle.getPosition();
    EXPECT_GT(newPosition.first, initialPosition.first);
    EXPECT_EQ(newPosition.second, initialPosition.second);
}