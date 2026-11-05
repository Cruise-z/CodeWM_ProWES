/*
 * test_main.cpp
 *
 * Automated test file for the Pong game.
 * This file tests the basic runtime wiring and one small core rule.
 */

#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring by ensuring the Game can be instantiated and run without throwing exceptions
TEST(GameTest, CanBeInstantiatedAndRun) {
    // This test ensures that the Game class can be instantiated and run without throwing exceptions
    // It's a basic wiring test to ensure all components are correctly linked together
    
    Game game;
    
    // Since run() is void, we just check that it doesn't throw
    ASSERT_NO_THROW(game.run());
}

// Test one small core rule: Ball movement logic
TEST(BallTest, MovementLogic) {
    // Create a ball at position (10, 10) with velocity (2, -1)
    Ball ball(10, 10, 2, -1);
    
    // Move the ball
    ball.move();
    
    // Check that the ball has moved correctly
    EXPECT_EQ(ball.getX(), 12);  // x = 10 + 2
    EXPECT_EQ(ball.getY(), 9);   // y = 10 + (-1)
}

// Test one small core rule: Paddle movement logic
TEST(PaddleTest, MovementLogic) {
    // Create a paddle at position (50, 200)
    Paddle paddle(50, 200);
    
    // Move the paddle up by 10 units
    paddle.moveUp(10);
    
    // Check that the paddle has moved correctly
    EXPECT_EQ(paddle.getY(), 190);  // y = 200 - 10
    
    // Move the paddle down by 15 units
    paddle.moveDown(15);
    
    // Check that the paddle has moved correctly
    EXPECT_EQ(paddle.getY(), 205);  // y = 190 + 15
}

// Test one small core rule: Brick destruction logic
TEST(BrickTest, DestructionLogic) {
    // Create a brick at position (100, 150) with health 1
    Brick brick(100, 150, 1);
    
    // Destroy the brick
    brick.destroy();
    
    // Check that the brick is destroyed
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule: Collision detection
TEST(CollisionTest, DetectionLogic) {
    // Create a ball at position (10, 10) with velocity (2, -1)
    Ball ball(10, 10, 2, -1);
    
    // Create a paddle at position (15, 15) with width 10 and height 50
    Paddle paddle(15, 15, 10, 50);
    
    // Create a collision detector
    Collision collision;
    
    // Check if collision occurs
    bool collided = collision.detect(ball, paddle);
    
    // In this case, there should be no collision since ball is far from paddle
    EXPECT_FALSE(collided);
}

// Test one small core rule: Score updating logic
TEST(ScoreTest, UpdateLogic) {
    // Create a score object
    Score score;
    
    // Update score by 10 points
    score.update(10);
    
    // Check that score was updated correctly
    EXPECT_EQ(score.getPoints(), 10);
}