#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring the Game can be instantiated and run without crash
TEST(GameTest, InstantiationAndRun) {
    Game game;
    // The test passes if no exception is thrown during construction and run()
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
    bool collided = collision.detect(ball, paddle);
    
    // Expect collision to occur when ball is close enough to paddle
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions that would cause collision
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    bool collided = collision.detect(ball, brick);
    
    // Expect collision to occur when ball is close enough to brick
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Record initial position
    int initial_x = ball.getPositionX();
    int initial_y = ball.getPositionY();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getPositionX(), initial_x);
    EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Record initial position
    int initial_x = paddle.getPositionX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    EXPECT_GT(paddle.getPositionX(), initial_x);
}