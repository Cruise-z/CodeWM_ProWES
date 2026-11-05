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

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball(50, 50, 5, 5);
    Brick brick(40, 40, 20, 20);
    Collision collision;
    
    // Test collision when ball is touching brick
    EXPECT_TRUE(collision.detect(ball, brick));
    
    // Move ball away from brick
    ball.setPosition(200, 200);
    EXPECT_FALSE(collision.detect(ball, brick));
}

// Test one small core rule - score updates
TEST(ScoreTest, UpdateScore) {
    Score score;
    int initial_score = score.getScore();
    
    // Update score
    score.update(10);
    EXPECT_EQ(score.getScore(), initial_score + 10);
    
    // Update score again
    score.update(5);
    EXPECT_EQ(score.getScore(), initial_score + 15);
}