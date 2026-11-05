#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
TEST(GameTest, InstantiationAndBasicRun) {
    Game game;
    // The test simply ensures that the Game object can be created and the run method executed
    // without throwing exceptions or crashing. The actual game loop behavior is tested
    // through more specific unit tests below.
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallPaddleCollision) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(90, 150, 100, 20);
    Collision collision;
    
    // Move ball towards paddle
    ball.move();
    
    // Check if collision occurs
    bool collided = collision.detect(ball, paddle);
    
    // Expect collision since ball is moving toward paddle and is within range
    EXPECT_TRUE(collided);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallBrickCollision) {
    Ball ball(50, 50, 5, 5);
    Brick brick(40, 40, 20, 20);
    Collision collision;
    
    // Move ball towards brick
    ball.move();
    
    // Check if collision occurs
    bool collided = collision.detect(ball, brick);
    
    // Expect collision since ball is moving toward brick and is within range
    EXPECT_TRUE(collided);
}

// Test one small core rule - score update when brick is destroyed
TEST(ScoreTest, UpdateScore) {
    Score score;
    
    // Initial score should be zero
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement logic
TEST(BallTest, Movement) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initial_x = ball.getX();
    int initial_y = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getX(), initial_x);
    EXPECT_NE(ball.getY(), initial_y);
}

// Test one small core rule - paddle movement logic
TEST(PaddleTest, Movement) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initial_x = paddle.getX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    EXPECT_GT(paddle.getX(), initial_x);
}

// Test one small core rule - brick destruction
TEST(BrickTest, Destruction) {
    Brick brick(50, 50, 20, 20);
    
    // Brick should initially be alive
    EXPECT_TRUE(brick.isAlive());
    
    // Destroy the brick
    brick.destroy();
    
    // Brick should no longer be alive
    EXPECT_FALSE(brick.isAlive());
}