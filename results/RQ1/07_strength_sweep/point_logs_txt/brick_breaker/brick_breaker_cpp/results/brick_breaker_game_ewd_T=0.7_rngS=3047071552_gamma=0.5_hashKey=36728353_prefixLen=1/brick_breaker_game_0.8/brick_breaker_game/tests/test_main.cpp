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
    // The test passes if we can create the game object and the run method doesn't throw
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Simulate a collision
    bool collided = collision.detect(ball, paddle);
    
    // Expect collision to occur when ball hits paddle
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball(50, 50, 5, 5);
    Brick brick(40, 40, 20, 20);
    
    Collision collision;
    
    // Simulate a collision
    bool collided = collision.detect(ball, brick);
    
    // Expect collision to occur when ball hits brick
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should now be 10
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Check that ball has moved
    EXPECT_NE(ball.getX(), initialX);
    EXPECT_NE(ball.getY(), initialY);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initialX = paddle.getX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Check that paddle has moved right
    EXPECT_GT(paddle.getX(), initialX);
    
    // Move the paddle left
    paddle.moveLeft();
    
    // Check that paddle has moved back
    EXPECT_EQ(paddle.getX(), initialX);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick(100, 100, 20, 20);
    
    // Brick should initially be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be destroyed
    EXPECT_FALSE(brick.isAlive());
}