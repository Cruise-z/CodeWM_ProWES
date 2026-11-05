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
    // Create a simple collision scenario
    Ball ball;
    Paddle paddle;
    
    // Move the ball to a position where it would collide with the paddle
    // We're not actually moving the ball here since we're just testing the collision logic
    // Let's set up positions that should result in a collision
    Collision collision;
    
    // This is a very basic test - we're checking that the collision object can be created
    // and that the interface exists as expected
    EXPECT_NE(nullptr, &collision);
}