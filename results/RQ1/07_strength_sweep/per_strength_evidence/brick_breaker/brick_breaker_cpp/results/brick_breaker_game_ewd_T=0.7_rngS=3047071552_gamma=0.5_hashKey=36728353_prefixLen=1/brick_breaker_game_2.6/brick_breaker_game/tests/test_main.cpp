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
    // The test passes if we can create the object and the destructor doesn't crash
    EXPECT_NO_THROW(Game game2);
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions where collision should occur
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Check if collision is detected
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions where collision should occur
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    
    // Check if collision is detected
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getScore(), 10);
}

// Test one small core rule - ball movement logic
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Store initial position
    int initial_x = ball.getPositionX();
    int initial_y = ball.getPositionY();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getPositionX(), initial_x);
    EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement logic
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Store initial position
    int initial_x = paddle.getPositionX();
    
    // Move the paddle right
    paddle.move(10);
    
    // Position should have changed
    EXPECT_GT(paddle.getPositionX(), initial_x);
}