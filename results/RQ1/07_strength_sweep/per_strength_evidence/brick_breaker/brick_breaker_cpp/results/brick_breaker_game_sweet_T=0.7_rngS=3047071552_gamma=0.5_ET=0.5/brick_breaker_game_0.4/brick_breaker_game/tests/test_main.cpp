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
    ball.setPosition(100, 290);  // Near bottom of screen
    paddle.setPosition(90, 300); // Positioned to collide with ball
    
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
    brick.setPosition(45, 45);
    brick.setDestroyed(false); // Make sure brick is not destroyed
    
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
    EXPECT_EQ(score.getPoints(), 10);
    
    // Update score again
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
    auto initialPos = ball.getPosition();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    auto newPos = ball.getPosition();
    EXPECT_NE(initialPos.first, newPos.first);
    EXPECT_NE(initialPos.second, newPos.second);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Get initial position
    auto initialPos = paddle.getPosition();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    auto newPos = paddle.getPosition();
    EXPECT_GT(newPos.first, initialPos.first);
    EXPECT_EQ(newPos.second, initialPos.second);
}