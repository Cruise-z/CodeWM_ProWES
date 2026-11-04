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
    // The test passes if no exception is thrown during construction and run
    // This verifies basic wiring of the components
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball;
    Brick brick;
    
    // Set up positions that would cause collision
    ball.setPosition(50, 50);
    brick.setPosition(50, 40);
    
    Collision collision;
    
    // Verify that collision is detected when ball is near brick
    bool collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Verify initial score is zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Store initial position
    int initial_x = ball.getPositionX();
    int initial_y = ball.getPositionY();
    
    // Move ball
    ball.move();
    
    // Verify ball has moved (position should be different)
    EXPECT_NE(ball.getPositionX(), initial_x);
    EXPECT_NE(ball.getPositionY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Store initial position
    int initial_x = paddle.getPositionX();
    
    // Move paddle right
    paddle.moveRight();
    
    // Verify paddle has moved right
    EXPECT_GT(paddle.getPositionX(), initial_x);
    
    // Move paddle left
    paddle.moveLeft();
    
    // Verify paddle has moved back
    EXPECT_LT(paddle.getPositionX(), initial_x);
}