#include <cassert>
#include <memory>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    // Verify that we can create a game instance
    Game game;
    
    // Verify that game can be constructed without exceptions
    assert(true); // If we reach here, construction was successful
}

// Test one small core rule: collision detection
void test_collision_detection() {
    // Create objects for testing
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Test basic collision detection functionality
    // This tests the core rule logic in Collision.cpp
    
    // Initialize positions for testing
    ball.setPosition(100, 100);
    paddle.setPosition(100, 200);
    brick.setPosition(150, 150);
    
    // Test collision between ball and paddle
    bool paddle_collision = collision.detect(ball, paddle);
    assert(paddle_collision == true); // Should collide based on test setup
    
    // Test collision between ball and brick
    bool brick_collision = collision.detect(ball, brick);
    assert(brick_collision == true); // Should collide based on test setup
    
    // Test no collision when objects are far apart
    ball.setPosition(100, 100);
    brick.setPosition(300, 300); // Far away
    bool no_collision = collision.detect(ball, brick);
    assert(no_collision == false); // Should not collide
    
    // Test score update functionality
    score.update(10);
    assert(score.getScore() == 10);
    
    // Test multiple score updates
    score.update(5);
    assert(score.getScore() == 15);
}

int main() {
    try {
        test_runtime_wiring();
        test_collision_detection();
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}