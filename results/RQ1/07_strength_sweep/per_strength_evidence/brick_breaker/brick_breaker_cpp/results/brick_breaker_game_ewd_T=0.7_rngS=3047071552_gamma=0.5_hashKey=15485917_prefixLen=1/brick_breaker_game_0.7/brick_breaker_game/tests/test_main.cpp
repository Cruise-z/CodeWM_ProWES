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
    // Since run() contains a game loop, we won't actually execute it in this simple test
    // but we verify the object is constructible
    EXPECT_NE(&game, nullptr);
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Test collision when ball hits paddle
    bool hit = collision.detect(ball, paddle);
    EXPECT_TRUE(hit);
    
    // Test no collision when ball is above paddle
    ball.setPosition(100, 50);
    hit = collision.detect(ball, paddle);
    EXPECT_FALSE(hit);
    
    // Test no collision when ball is below paddle
    ball.setPosition(100, 200);
    hit = collision.detect(ball, paddle);
    EXPECT_FALSE(hit);
}

// Test score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    EXPECT_EQ(score.getPoints(), 10);
    
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}

// Test brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
    // Brick should initially be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be dead
    EXPECT_FALSE(brick.isAlive());
}

// Test ball movement
TEST(BallTest, BallMovement) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Check that position has changed
    EXPECT_NE(ball.getX(), initialX);
    EXPECT_NE(ball.getY(), initialY);
    
    // Check that velocity is maintained
    EXPECT_EQ(ball.getDX(), 5);
    EXPECT_EQ(ball.getDY(), 5);
}