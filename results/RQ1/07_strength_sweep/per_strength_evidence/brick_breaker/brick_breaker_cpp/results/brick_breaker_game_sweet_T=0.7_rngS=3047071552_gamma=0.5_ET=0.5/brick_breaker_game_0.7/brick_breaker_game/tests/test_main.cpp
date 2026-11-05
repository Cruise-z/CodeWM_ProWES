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
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should now be 10
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
    int initialX = ball.getPosition().first;
    int initialY = ball.getPosition().second;
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getPosition().first, initialX);
    EXPECT_NE(ball.getPosition().second, initialY);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Get initial position
    int initialX = paddle.getPosition().first;
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    EXPECT_GT(paddle.getPosition().first, initialX);
}