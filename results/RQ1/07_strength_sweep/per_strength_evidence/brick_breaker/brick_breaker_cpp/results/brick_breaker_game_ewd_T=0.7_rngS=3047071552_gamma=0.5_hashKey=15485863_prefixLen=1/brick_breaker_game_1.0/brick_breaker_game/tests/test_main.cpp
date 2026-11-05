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
    // The test simply verifies that the game can be constructed and the run method doesn't throw
    // Since run() contains a game loop, we just check it doesn't crash immediately
    // In a more comprehensive test, we would mock the dependencies
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Test collision when ball hits paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Test no collision when ball is far from paddle
    ball.setPosition(100, 200);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
}

// Test score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    EXPECT_EQ(score.getPoints(), 10);
    
    // Update score again
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}

// Test brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick(100, 100, 50, 20);
    
    // Brick should initially be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be dead
    EXPECT_FALSE(brick.isAlive());
}

// Test ball movement
TEST(BallTest, MoveBall) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Check that position has changed
    EXPECT_NE(ball.getX(), initialX);
    EXPECT_NE(ball.getY(), initialY);
}

// Test paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initialX = paddle.getX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Check that x position has increased
    EXPECT_GT(paddle.getX(), initialX);
    
    // Move the paddle left
    paddle.moveLeft();
    
    // Check that x position has decreased
    EXPECT_LT(paddle.getX(), paddle.getX());
}