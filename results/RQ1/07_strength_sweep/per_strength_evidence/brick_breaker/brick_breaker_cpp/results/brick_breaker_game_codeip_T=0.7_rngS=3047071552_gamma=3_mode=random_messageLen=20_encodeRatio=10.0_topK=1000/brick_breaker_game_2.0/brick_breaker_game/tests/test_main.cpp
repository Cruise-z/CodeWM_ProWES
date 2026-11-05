#include <gtest/gtest.h>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring - ensuring Game can be instantiated and run without exceptions
TEST(GameTest, CanBeInstantiatedAndRun) {
    Game game;
    // The test simply verifies that Game can be constructed and run without throwing exceptions
    // This validates the basic wiring of the system components
    EXPECT_NO_THROW(game.run());
}

// Test one small core rule - collision detection between ball and paddle
TEST(CollisionTest, BallCollidesWithPaddle) {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    
    Collision collision;
    
    // Check if collision occurs when ball is near paddle
    bool result = collision.detect(ball, paddle);
    
    // Since ball starts at (100, 100) and paddle at (100, 150), they should collide
    EXPECT_TRUE(result);
}

// Test one small core rule - collision detection between ball and brick
TEST(CollisionTest, BallCollidesWithBrick) {
    Ball ball(50, 50, 5, 5);
    Brick brick(40, 40, 20, 20);
    
    Collision collision;
    
    // Check if collision occurs when ball is near brick
    bool result = collision.detect(ball, brick);
    
    // Since ball starts at (50, 50) and brick at (40, 40), they should collide
    EXPECT_TRUE(result);
}

// Test one small core rule - scoring when brick is destroyed
TEST(ScoreTest, UpdateScoreWhenBrickDestroyed) {
    Score score;
    int initial_score = score.getScore();
    
    // Simulate destroying a brick
    score.update(10); // Adding 10 points
    
    int final_score = score.getScore();
    
    // Verify score was updated correctly
    EXPECT_EQ(final_score, initial_score + 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovesCorrectly) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initial_x = ball.getX();
    int initial_y = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Check that ball has moved
    EXPECT_NE(ball.getX(), initial_x);
    EXPECT_NE(ball.getY(), initial_y);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovesCorrectly) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initial_x = paddle.getX();
    
    // Move the paddle right
    paddle.move(10);
    
    // Check that paddle has moved
    EXPECT_NE(paddle.getX(), initial_x);
}