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
    ASSERT_TRUE(collided);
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
    ASSERT_TRUE(collided);
}

// Test one small core rule - score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initialize score
    score.update(10);
    
    // Verify score was updated correctly
    ASSERT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, MoveBall) {
    Ball ball;
    
    // Get initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Verify ball moved (simple check - actual movement logic may vary)
    ASSERT_NE(ball.getX(), initialX);
    ASSERT_NE(ball.getY(), initialY);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, MovePaddle) {
    Paddle paddle;
    
    // Get initial position
    int initialX = paddle.getX();
    
    // Move the paddle
    paddle.move();
    
    // Verify paddle moved (simple check - actual movement logic may vary)
    ASSERT_NE(paddle.getX(), initialX);
}

// Test one small core rule - brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick;
    
    // Initially brick should be alive
    ASSERT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now destroyed
    ASSERT_FALSE(brick.isAlive());
}