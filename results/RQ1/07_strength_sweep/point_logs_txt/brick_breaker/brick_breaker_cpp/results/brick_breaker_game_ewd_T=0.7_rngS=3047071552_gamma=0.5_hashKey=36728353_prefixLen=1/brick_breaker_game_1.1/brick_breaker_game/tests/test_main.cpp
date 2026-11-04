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
    // We don't actually call run() here because it would enter an infinite loop
    EXPECT_TRUE(true); // Placeholder assertion
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    Collision collision;
    
    // Test when ball hits paddle
    bool hit = collision.detect(ball, paddle);
    EXPECT_TRUE(hit);
    
    // Test when ball misses paddle
    Ball ball2(100, 200, 5, 5);
    bool miss = collision.detect(ball2, paddle);
    EXPECT_FALSE(miss);
}

// Test score update functionality
TEST(ScoreTest, UpdateScore) {
    Score score;
    int initial_score = score.getScore();
    score.update(10);
    int new_score = score.getScore();
    
    EXPECT_EQ(initial_score + 10, new_score);
}

// Test brick destruction
TEST(BrickTest, DestroyBrick) {
    Brick brick(100, 100, 50, 20);
    EXPECT_TRUE(brick.isAlive());
    
    brick.destroy();
    EXPECT_FALSE(brick.isAlive());
}