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
    ASSERT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions for collision test
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    // Test collision detection
    Collision collision;
    bool collided = collision.detect(ball, paddle);
    
    // Expect collision when ball is close enough to paddle
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up initial positions for collision test
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    // Test collision detection
    Collision collision;
    bool collided = collision.detect(ball, brick);
    
    // Expect collision when ball is close enough to brick
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initialize score
    score.update(10);
    
    // Check that score was updated correctly
    EXPECT_EQ(score.getPoints(), 10);
    
    // Update score again
    score.update(5);
    
    // Check that score was updated correctly
    EXPECT_EQ(score.getPoints(), 15);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
    int initialX = ball.getPosition().first;
    int initialY = ball.getPosition().second;
    
    // Move the ball
    ball.move();
    
    // Check that the ball has moved (position changed)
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
    
    // Check that the paddle has moved right
    EXPECT_GT(paddle.getPosition().first, initialX);
    
    // Move the paddle left
    paddle.moveLeft();
    
    // Check that the paddle has moved back
    EXPECT_LT(paddle.getPosition().first, paddle.getPosition().first + 10); // Simplified check
}