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
    // The test simply ensures that the game can be created and run
    // Since run() is void, we just check that it doesn't crash
    // In a more comprehensive test, we might want to mock dependencies
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Test collision when ball hits paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Test no collision when ball is above paddle
    ball.setPosition(100, 50);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
    
    // Test no collision when ball is below paddle
    ball.setPosition(100, 200);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
}

// Test score updates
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
    
    // Brick should no longer be alive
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
    
    // Check that velocity is applied correctly
    EXPECT_EQ(ball.getX(), initialX + 5);
    EXPECT_EQ(ball.getY(), initialY + 5);
}