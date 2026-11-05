#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring the Game can be instantiated and run without crash
TEST(GameTest, InstantiationAndRun) {
    Game game;
    // The test simply ensures no crash occurs during construction and run
    // Since run() is a void method, we're mainly testing that it doesn't throw
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(50, 50, 2, 2);
    Paddle paddle(50, 90, 100, 10);
    
    Collision collision;
    
    // Test collision when ball is at paddle level and within paddle bounds
    ball.setPosition(50, 88);  // Just above paddle
    bool collided = collision.detect(ball, paddle);
    EXPECT_TRUE(collided);
    
    // Test no collision when ball is below paddle
    ball.setPosition(50, 92);  // Below paddle
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
    
    // Test no collision when ball is outside paddle horizontally
    ball.setPosition(150, 88);  // Right of paddle
    collided = collision.detect(ball, paddle);
    EXPECT_FALSE(collided);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(10, 10, 50, 20);
    
    // Initially brick should be alive
    EXPECT_TRUE(brick.isAlive());
    
    // After destroying, brick should be dead
    brick.destroy();
    EXPECT_FALSE(brick.isAlive());
}

// Test one small core rule - score updates
TEST(ScoreTest, ScoreUpdate) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getScore(), 0);
    
    // Update score by 10 points
    score.update(10);
    EXPECT_EQ(score.getScore(), 10);
    
    // Update score again by 5 points
    score.update(5);
    EXPECT_EQ(score.getScore(), 15);
}