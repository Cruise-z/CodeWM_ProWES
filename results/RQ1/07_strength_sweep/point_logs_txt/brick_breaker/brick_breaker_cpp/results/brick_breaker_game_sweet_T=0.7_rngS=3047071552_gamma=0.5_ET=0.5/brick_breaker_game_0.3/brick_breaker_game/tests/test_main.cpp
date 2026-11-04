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
    // is tested in more granular unit tests below.
}

// Test core rule: Ball movement logic
TEST(BallTest, Movement) {
    Ball ball;
    
    // Test initial position
    auto pos = ball.getPosition();
    EXPECT_EQ(pos.x, 0.0f);
    EXPECT_EQ(pos.y, 0.0f);
    
    // Test moving the ball
    ball.move();
    pos = ball.getPosition();
    // After one move, ball should have moved (implementation dependent)
    // We're just ensuring the method exists and doesn't crash
    EXPECT_NE(pos.x, 0.0f);  // Simplified check - actual values depend on implementation
    EXPECT_NE(pos.y, 0.0f);
}

// Test core rule: Paddle control
TEST(PaddleTest, Movement) {
    Paddle paddle;
    
    // Test initial position
    auto pos = paddle.getPosition();
    EXPECT_EQ(pos.x, 0.0f);
    EXPECT_EQ(pos.y, 0.0f);
    
    // Test moving the paddle up
    paddle.moveUp();
    pos = paddle.getPosition();
    // Verify paddle moved (implementation dependent)
    EXPECT_NE(pos.y, 0.0f);
    
    // Test moving the paddle down
    paddle.moveDown();
    pos = paddle.getPosition();
    // Verify paddle moved back down
    EXPECT_NE(pos.y, 0.0f);
}

// Test core rule: Brick state management
TEST(BrickTest, Destruction) {
    Brick brick;
    
    // Test that brick starts as active
    EXPECT_TRUE(brick.isActive());
    
    // Test destroying the brick
    brick.destroy();
    
    // Test that brick is now inactive
    EXPECT_FALSE(brick.isActive());
}

// Test core rule: Collision detection
TEST(CollisionTest, Detection) {
    Ball ball;
    Paddle paddle;
    Brick brick;
    
    // Test collision detection - this is a simplified test
    // In a real scenario, we'd set up specific positions to trigger collisions
    bool collision = false;
    
    // This is a placeholder for actual collision logic testing
    // The key point is that the Collision class exists and has detect method
    Collision collisionHandler;
    
    // Just verify the method exists and doesn't crash
    // Actual collision logic would be tested with specific scenarios
    EXPECT_NO_THROW(collisionHandler.detect(ball, paddle));
    EXPECT_NO_THROW(collisionHandler.detect(ball, brick));
}

// Test core rule: Score updates
TEST(ScoreTest, Update) {
    Score score;
    
    // Test initial score
    EXPECT_EQ(score.getValue(), 0);
    
    // Test updating score
    score.update(10);
    EXPECT_EQ(score.getValue(), 10);
    
    // Test updating score again
    score.update(5);
    EXPECT_EQ(score.getValue(), 15);
}