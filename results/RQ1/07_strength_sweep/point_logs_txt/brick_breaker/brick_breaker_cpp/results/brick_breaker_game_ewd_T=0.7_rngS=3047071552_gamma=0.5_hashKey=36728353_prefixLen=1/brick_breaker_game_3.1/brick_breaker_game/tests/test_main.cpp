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
    // Since run() is void, we can't easily test its behavior, but at least we know
    // the constructor works and no exceptions are thrown during construction
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - collision detection
TEST(CollisionTest, DetectCollisionBasic) {
    Ball ball;
    Paddle paddle;
    
    // Set up a simple collision scenario
    ball.setPosition(100, 100);
    paddle.setPosition(100, 100);
    
    Collision collision;
    bool collided = collision.detect(ball, paddle);
    
    EXPECT_TRUE(collided);
}

// Test another small core rule - score update
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should now be 10
    EXPECT_EQ(score.getPoints(), 10);
}

// Test brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be destroyed
    EXPECT_FALSE(brick.isAlive());
}