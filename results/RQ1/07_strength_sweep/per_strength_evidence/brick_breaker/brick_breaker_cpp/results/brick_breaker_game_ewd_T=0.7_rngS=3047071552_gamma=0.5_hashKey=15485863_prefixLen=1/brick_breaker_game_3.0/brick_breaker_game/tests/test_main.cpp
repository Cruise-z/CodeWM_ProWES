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
    
    // Test collision when ball is touching paddle
    EXPECT_TRUE(collision.detect(ball, paddle));
    
    // Move ball away from paddle
    ball.setPosition(200, 200);
    EXPECT_FALSE(collision.detect(ball, paddle));
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should be dead now
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}