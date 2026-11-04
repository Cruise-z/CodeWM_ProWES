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
    
    // Since ball starts at (100,100) and moves by (5,5), and paddle at (90,150),
    // they should collide given their sizes
    EXPECT_TRUE(collided);
}

// Test one small core rule - brick destruction
TEST(BrickTest, BrickDestruction) {
    Brick brick(100, 100, 50, 20);
    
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
    EXPECT_EQ(score.getPoints(), 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    EXPECT_EQ(score.getPoints(), 10);
}

// Test one small core rule - ball movement
TEST(BallTest, BallMovement) {
    Ball ball(100, 100, 5, 5);
    
    // Store initial position
    int initialX = ball.getX();
    int initialY = ball.getY();
    
    // Move the ball
    ball.move();
    
    // Position should have changed
    EXPECT_NE(ball.getX(), initialX);
    EXPECT_NE(ball.getY(), initialY);
}

// Test one small core rule - paddle movement
TEST(PaddleTest, PaddleMovement) {
    Paddle paddle(100, 100, 100, 20);
    
    // Store initial position
    int initialX = paddle.getX();
    
    // Move the paddle right
    paddle.moveRight();
    
    // Position should have changed
    EXPECT_GT(paddle.getX(), initialX);
}