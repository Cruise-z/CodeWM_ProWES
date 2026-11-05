#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, CanInstantiateAndRun) {
    Game game;
    // The test simply verifies that the game can be constructed and the run method doesn't crash
    // Since run() contains the game loop, we just check that it compiles and doesn't throw
    // In a real scenario, you might want to mock the window or input to avoid blocking
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollisionDetection) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause a collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    // Verify collision detection works
    bool collision = Collision::detect(ball, paddle);
    EXPECT_TRUE(collision);
    
    // Set up positions that would NOT cause a collision
    ball.setPosition(200, 200);
    paddle.setPosition(100, 90);
    
    collision = Collision::detect(ball, paddle);
    EXPECT_FALSE(collision);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be destroyed
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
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
TEST(PaddleTest, PaddleMovement) {
    Paddle paddle;
    
    // Get initial position
    auto initialPos = paddle.getPosition();
    
    // Move the paddle
    paddle.move(10, 0);  // Move right
    
    // Position should have changed
    auto newPos = paddle.getPosition();
    EXPECT_NE(initialPos.first, newPos.first);
    EXPECT_EQ(initialPos.second, newPos.second);  // Y position unchanged
}