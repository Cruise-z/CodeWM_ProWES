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

// Test that the Game class can be instantiated and run without throwing exceptions
TEST(GameTest, CanBeInstantiatedAndRun) {
    // This test ensures basic runtime wiring works
    Game game;
    // If we get here without exception, the basic wiring is working
    EXPECT_NO_THROW(game.run());
}

// Test that Ball movement logic works correctly
TEST(BallTest, MovementLogic) {
    Ball ball;
    
    // Initial position check
    auto initial_pos = ball.getPosition();
    EXPECT_EQ(initial_pos.first, 0);
    EXPECT_EQ(initial_pos.second, 0);
    
    // Move the ball and check new position
    ball.move();
    auto new_pos = ball.getPosition();
    EXPECT_NE(new_pos.first, initial_pos.first);
    EXPECT_NE(new_pos.second, initial_pos.second);
}

// Test that Paddle movement logic works correctly
TEST(PaddleTest, MovementLogic) {
    Paddle paddle;
    
    // Initial position check
    auto initial_pos = paddle.getPosition();
    EXPECT_EQ(initial_pos.first, 0);
    EXPECT_EQ(initial_pos.second, 0);
    
    // Move the paddle up and check new position
    paddle.moveUp();
    auto pos_up = paddle.getPosition();
    EXPECT_LT(pos_up.second, initial_pos.second);
    
    // Move the paddle down and check new position
    paddle.moveDown();
    auto pos_down = paddle.getPosition();
    EXPECT_GT(pos_down.second, pos_up.second);
}

// Test that Brick destruction logic works correctly
TEST(BrickTest, DestructionLogic) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should be dead after destruction
    EXPECT_FALSE(brick.isAlive());
}

// Test that Collision detection logic works correctly
TEST(CollisionTest, DetectionLogic) {
    Ball ball;
    Paddle paddle;
    Brick brick;
    
    // Simple collision check (this is a simplified test)
    // In real implementation this would check actual positions and bounding boxes
    bool collision_result = Collision::detect(ball, paddle);
    EXPECT_FALSE(collision_result);  // No actual collision in test setup
    
    // Test with a brick that should be considered as colliding
    collision_result = Collision::detect(ball, brick);
    EXPECT_FALSE(collision_result);  // No actual collision in test setup
}

// Test that Score updating logic works correctly
TEST(ScoreTest, UpdateLogic) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getValue(), 0);
    
    // Update score
    score.update();
    EXPECT_EQ(score.getValue(), 1);
    
    // Update score again
    score.update();
    EXPECT_EQ(score.getValue(), 2);
}