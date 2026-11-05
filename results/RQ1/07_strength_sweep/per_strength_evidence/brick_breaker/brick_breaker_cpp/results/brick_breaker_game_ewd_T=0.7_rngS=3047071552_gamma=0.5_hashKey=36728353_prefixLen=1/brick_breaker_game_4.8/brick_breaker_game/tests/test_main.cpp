#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure we can create and run the game
TEST(GameTest, CanCreateAndRun) {
    Game game;
    // The test just verifies that the game can be instantiated and run without crashing
    // Since run() is void, we can't easily test its output, but we can ensure it doesn't throw
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection
TEST(CollisionTest, DetectCollisionBasic) {
    // Create objects for testing
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Initialize positions for testing
    ball.setPosition(100, 100);
    paddle.setPosition(100, 50);
    brick.setPosition(100, 80);
    
    // Test collision between ball and paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Test collision between ball and brick
    collided = collision.detect(ball, brick);
    EXPECT_TRUE(collided);
    
    // Test no collision when far apart
    ball.setPosition(200, 200);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
}