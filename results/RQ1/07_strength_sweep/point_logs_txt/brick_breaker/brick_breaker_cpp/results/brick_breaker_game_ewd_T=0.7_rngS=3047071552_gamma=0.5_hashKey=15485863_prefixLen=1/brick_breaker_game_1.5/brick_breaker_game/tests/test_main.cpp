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
    // Since run() is void, we just verify no exceptions are thrown
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Test collision when ball hits paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Test no collision when ball is above paddle
    ball.setPosition(100, 50);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
    
    // Test no collision when ball is below paddle
    ball.setPosition(100, 200);
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
}

// Test score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be 0
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    EXPECT_EQ(score.getPoints(), 10);
    
    // Update score again
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}

// Test brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
    // Brick should initially be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be dead
    EXPECT_FALSE(brick.isAlive());
}