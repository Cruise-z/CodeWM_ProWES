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
    
    // Initial position
    auto initial_pos = ball.getPosition();
    EXPECT_EQ(initial_pos.x, 0);
    EXPECT_EQ(initial_pos.y, 0);
    
    // Move the ball
    ball.move();
    
    // After moving, position should change
    auto new_pos = ball.getPosition();
    EXPECT_NE(new_pos.x, initial_pos.x);
    EXPECT_NE(new_pos.y, initial_pos.y);
}

// Test that Paddle movement logic works correctly
TEST(PaddleTest, MovementLogic) {
    Paddle paddle;
    
    // Initial position
    auto initial_pos = paddle.getPosition();
    EXPECT_EQ(initial_pos.x, 0);
    EXPECT_EQ(initial_pos.y, 0);
    
    // Move the paddle up
    paddle.moveUp();
    
    // After moving up, y-coordinate should increase
    auto new_pos = paddle.getPosition();
    EXPECT_GT(new_pos.y, initial_pos.y);
    
    // Move the paddle down
    paddle.moveDown();
    
    // After moving down, y-coordinate should decrease
    auto final_pos = paddle.getPosition();
    EXPECT_LT(final_pos.y, new_pos.y);
}

// Test that Brick destruction logic works correctly
TEST(BrickTest, DestructionLogic) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // After destruction, brick should be dead
    EXPECT_FALSE(brick.isAlive());
}

// Test that Collision detection logic works correctly
TEST(CollisionTest, DetectionLogic) {
    Ball ball;
    Paddle paddle;
    Brick brick;
    
    // Simple collision check (will fail until actual implementation)
    // This test ensures that collision methods exist and are callable
    EXPECT_NO_THROW(Collision::detect(ball, paddle));
    EXPECT_NO_THROW(Collision::detect(ball, brick));
}

// Test that Score updating logic works correctly
TEST(ScoreTest, UpdateLogic) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getValue(), 0);
    
    // Update score
    score.update();
    
    // After update, score should increment
    EXPECT_EQ(score.getValue(), 1);
}