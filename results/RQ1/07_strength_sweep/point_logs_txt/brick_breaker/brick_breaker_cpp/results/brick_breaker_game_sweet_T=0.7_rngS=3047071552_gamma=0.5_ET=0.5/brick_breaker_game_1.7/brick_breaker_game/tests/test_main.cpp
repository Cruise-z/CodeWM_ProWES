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
    // Just test that the game can be constructed and run without throwing exceptions
    // The actual game loop logic is tested elsewhere
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Test collision detection
    bool collided = collision.detect(ball, paddle);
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
    
    // Test collision detection
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Test initial score
    EXPECT_EQ(score.getPoints(), 0);
    
    // Test score update
    score.update(10);
    EXPECT_EQ(score.getPoints(), 10);
    
    // Test multiple updates
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Test initial position
    EXPECT_EQ(ball.getPositionX(), 0);
    EXPECT_EQ(ball.getPositionY(), 0);
    
    // Move the ball
    ball.move();
    
    // Test new position (assuming default movement)
    EXPECT_NE(ball.getPositionX(), 0);
    EXPECT_NE(ball.getPositionY(), 0);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Test initial position
    EXPECT_EQ(paddle.getPositionX(), 0);
    EXPECT_EQ(paddle.getPositionY(), 0);
    
    // Move the paddle
    paddle.move();
    
    // Test new position (assuming default movement)
    EXPECT_NE(paddle.getPositionX(), 0);
    EXPECT_NE(paddle.getPositionY(), 0);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick;
    
    // Test that brick is initially alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Test that brick is now destroyed
    EXPECT_FALSE(brick.isAlive());
}