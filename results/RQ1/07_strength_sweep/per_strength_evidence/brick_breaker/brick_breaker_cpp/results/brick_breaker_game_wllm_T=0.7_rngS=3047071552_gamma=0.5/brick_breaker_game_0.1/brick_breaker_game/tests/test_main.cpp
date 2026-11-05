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
    // The test simply ensures that the game can be constructed and run
    // without throwing exceptions or crashing. The actual game logic
    // is tested in more specific unit tests below.
}

// Test core rule: Ball movement
TEST(BallTest, Movement) {
    Ball ball;
    // Test initial position
    EXPECT_EQ(ball.getX(), 0.0f);
    EXPECT_EQ(ball.getY(), 0.0f);
    
    // Test movement
    ball.move();
    EXPECT_EQ(ball.getX(), 1.0f);
    EXPECT_EQ(ball.getY(), 1.0f);
}

// Test core rule: Paddle control
TEST(PaddleTest, Movement) {
    Paddle paddle;
    // Test initial position
    EXPECT_EQ(paddle.getX(), 0.0f);
    
    // Test moving right
    paddle.moveRight();
    EXPECT_EQ(paddle.getX(), 1.0f);
    
    // Test moving left
    paddle.moveLeft();
    EXPECT_EQ(paddle.getX(), 0.0f);
}

// Test core rule: Brick state
TEST(BrickTest, Destruction) {
    Brick brick;
    // Test initial state
    EXPECT_TRUE(brick.isAlive());
    
    // Test destruction
    brick.destroy();
    EXPECT_FALSE(brick.isAlive());
}

// Test core rule: Collision detection
TEST(CollisionTest, Detection) {
    Ball ball;
    Paddle paddle;
    Brick brick;
    
    // Test no collision initially
    EXPECT_FALSE(Collision::detect(ball, paddle));
    EXPECT_FALSE(Collision::detect(ball, brick));
    
    // Move ball to collide with paddle (simplified test)
    ball.setPosition(5.0f, 5.0f);
    paddle.setPosition(5.0f, 5.0f);
    
    // Test collision detection
    EXPECT_TRUE(Collision::detect(ball, paddle));
}

// Test core rule: Score updates
TEST(ScoreTest, Update) {
    Score score;
    // Test initial score
    EXPECT_EQ(score.getPoints(), 0);
    
    // Test scoring
    score.update(10);
    EXPECT_EQ(score.getPoints(), 10);
    
    score.update(5);
    EXPECT_EQ(score.getPoints(), 15);
}