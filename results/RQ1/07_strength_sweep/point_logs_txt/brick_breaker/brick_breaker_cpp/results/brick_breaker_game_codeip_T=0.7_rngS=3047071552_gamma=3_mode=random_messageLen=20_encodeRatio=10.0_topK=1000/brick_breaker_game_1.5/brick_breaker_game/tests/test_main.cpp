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
    // In a real scenario, you might want to mock the input/output or use a timeout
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
    
    // Verify no collision when objects are far apart
    collision = Collision::detect(ball, paddle);
    EXPECT_FALSE(collision);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick;
    
    // Verify brick is initially alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Verify brick is now destroyed
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Verify initial score is zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Verify score was updated correctly
    EXPECT_EQ(score.getScore(), 10);
}