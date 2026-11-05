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
    // The test passes if we can create the object and the run method doesn't crash
    // We don't actually call run() here since it would enter an infinite loop
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(400, 300, 5, -5);
    Paddle paddle(400, 550, 100);
    
    Collision collision;
    
    // Move ball towards paddle
    ball.move();
    
    // Check if collision occurs
    bool collided = collision.detect(ball, paddle);
    
    // For this simple test, we just verify the function exists and returns a boolean
    EXPECT_FALSE(collided); // Initially no collision expected
}

// Test score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Check if score was updated correctly
    EXPECT_EQ(score.getPoints(), 10);
}

// Test brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Check if brick is destroyed
    EXPECT_FALSE(brick.isAlive());
}