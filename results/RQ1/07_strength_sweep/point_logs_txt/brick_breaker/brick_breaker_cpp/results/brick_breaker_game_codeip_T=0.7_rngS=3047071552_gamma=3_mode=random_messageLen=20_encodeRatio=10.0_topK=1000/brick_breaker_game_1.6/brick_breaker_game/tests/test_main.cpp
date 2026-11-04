#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring Game can be instantiated and run without crashing
TEST(GameTest, InstantiationAndRun) {
    Game game;
    // The test simply ensures that the game can be constructed and run
    // without throwing exceptions or crashing
    // Since run() is a void function, we just verify it doesn't crash
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause a collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Verify that collision detection works for ball-paddle
    bool result = collision.detect(ball, paddle);
    EXPECT_TRUE(result);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions that would cause a collision
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    
    // Verify that collision detection works for ball-brick
    bool result = collision.detect(ball, brick);
    EXPECT_TRUE(result);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initially score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Score should now be 10
    EXPECT_EQ(score.getScore(), 10);
}

// Test one small core rule - ball movement logic
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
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
    
    // Get initial position
    int initial_x = paddle.getPositionX();
    
    // Move the paddle right
    paddle.move(10);
    
    // Position should have changed
    EXPECT_GT(paddle.getPositionX(), initial_x);
}