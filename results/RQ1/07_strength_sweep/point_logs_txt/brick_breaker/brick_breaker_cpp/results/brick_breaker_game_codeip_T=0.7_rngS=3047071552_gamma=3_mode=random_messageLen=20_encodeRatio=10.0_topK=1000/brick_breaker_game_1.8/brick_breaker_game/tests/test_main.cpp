#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring Game can be instantiated and run without exceptions
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // The test simply verifies that Game can be constructed and run without throwing exceptions
    // This validates the basic wiring of the system
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallCollidesWithPaddle) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near paddle
    bool result = collision.detect(ball, paddle);
    EXPECT_TRUE(result);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallCollidesWithBrick) {
    Ball ball(50, 50, 5, 5);
    Brick brick(40, 40, 20, 20);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near brick
    bool result = collision.detect(ball, brick);
    EXPECT_TRUE(result);
}

// Test one small core rule - scoring functionality
TEST(ScoreTest, ScoreUpdatesCorrectly) {
    Score score;
    
    // Verify initial score is zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getScore(), 10);
}

// Test one small core rule - ball movement logic
TEST(BallTest, BallMovesCorrectly) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Verify ball moved correctly
    EXPECT_EQ(ball.getX(), initialX + 5);
    EXPECT_EQ(ball.getY(), initialY + 5);
}

// Test one small core rule - paddle movement logic
TEST(PaddleTest, PaddleMovesCorrectly) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initialX = paddle.getX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Verify paddle moved correctly
    EXPECT_EQ(paddle.getX(), initialX + 10);
    
    // Move the paddle left
    paddle.moveLeft();
    
    // Verify paddle moved back correctly
    EXPECT_EQ(paddle.getX(), initialX);
}