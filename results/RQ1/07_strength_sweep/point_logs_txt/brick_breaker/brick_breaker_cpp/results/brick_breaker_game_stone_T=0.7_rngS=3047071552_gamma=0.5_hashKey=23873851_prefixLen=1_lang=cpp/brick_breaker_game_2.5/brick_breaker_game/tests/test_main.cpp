#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring all components can be instantiated
TEST(GameTest, BasicInstantiation) {
    Game game;
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // All objects should be constructable
    EXPECT_NE(&game, nullptr);
    EXPECT_NE(&ball, nullptr);
    EXPECT_NE(&paddle, nullptr);
    EXPECT_NE(&brick, nullptr);
    EXPECT_NE(&collision, nullptr);
    EXPECT_NE(&score, nullptr);
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions that would cause collision
    ball.setPosition(100, 290);  // Near bottom of screen
    paddle.setPosition(90, 300); // Position near ball
    
    Collision collision;
    bool collided = collision.detect(ball, paddle);
    
    // Expect collision to occur
    EXPECT_TRUE(collided);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick;
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should now be destroyed
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score update
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getScore(), 10);
}