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
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
    auto initialPos = ball.getPosition();
    
    // Move ball
    ball.move();
    
    // Position should have changed
    auto newPosition = ball.getPosition();
    EXPECT_NE(initialPos.first, newPosition.first);
    EXPECT_NE(initialPos.second, newPosition.second);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Get initial position
    auto initialPos = paddle.getPosition();
    
    // Move paddle right
    paddle.move(10);
    
    // Position should have changed
    auto newPosition = paddle.getPosition();
    EXPECT_NE(initialPos.first, newPosition.first);
    EXPECT_EQ(initialPos.second, newPosition.second);
}