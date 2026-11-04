#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring all components can be instantiated
TEST(RuntimeWiringTest, AllComponentsInstantiable) {
    Game game;
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Just checking that objects can be created without throwing exceptions
    EXPECT_NE(&game, nullptr);
    EXPECT_NE(&ball, nullptr);
    EXPECT_NE(&paddle, nullptr);
    EXPECT_NE(&brick, nullptr);
    EXPECT_NE(&collision, nullptr);
    EXPECT_NE(&score, nullptr);
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionRuleTest, BallPaddleCollisionDetection) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 290);  // Near bottom of screen
    paddle.setPosition(90, 300); // Position where ball should hit paddle
    
    // Check collision detection
    bool collisionDetected = Collision::detect(ball, paddle);
    
    // Expect collision since ball is close to paddle
    EXPECT_TRUE(collisionDetected);
}

// Test one small core rule - brick destruction
TEST(BrickRuleTest, BrickDestruction) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should be dead now
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score update
TEST(ScoreRuleTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getScore(), 10);
}

// Test one small core rule - ball movement
TEST(BallRuleTest, BallMovement) {
    Ball ball;
    
    // Store initial position
    int initialX = ball.getPositionX();
    int initialY = ball.getPositionY();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getPositionX(), initialX);
    EXPECT_NE(ball.getPositionY(), initialY);
}