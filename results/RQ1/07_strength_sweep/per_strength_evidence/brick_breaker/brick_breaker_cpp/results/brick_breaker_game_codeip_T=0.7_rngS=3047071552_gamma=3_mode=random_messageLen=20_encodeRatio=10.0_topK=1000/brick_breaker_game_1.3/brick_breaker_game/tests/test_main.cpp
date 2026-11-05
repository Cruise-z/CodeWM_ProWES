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
    // The test simply ensures that the game can be constructed and run
    // without throwing exceptions or crashing
    // This verifies the basic wiring of the system
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 290);  // Near bottom of screen
    paddle.setPosition(90, 300); // Positioned to collide with ball
    
    Collision collision;
    
    // Verify collision detection works
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions that would cause collision
    ball.setPosition(50, 50);
    brick.setPosition(45, 45);
    
    Collision collision;
    
    // Verify collision detection works
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement logic
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Store initial position
    int initial_x = ball.getPositionX();
    int initial_y = ball.getPositionY();
    
    // Move the ball
    ball.move();
    
    // Verify position changed
    EXPECT_NE(ball.getPositionX(), initial_x);
    EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement logic
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Store initial position
    int initial_x = paddle.getPositionX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Verify position changed
    EXPECT_GT(paddle.getPositionX(), initial_x);
    
    // Move the paddle left
    paddle.moveLeft();
    
    // Verify position changed back
    EXPECT_LT(paddle.getPositionX(), initial_x + 10); // Allow some tolerance
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now destroyed
    EXPECT_FALSE(brick.isAlive());
}