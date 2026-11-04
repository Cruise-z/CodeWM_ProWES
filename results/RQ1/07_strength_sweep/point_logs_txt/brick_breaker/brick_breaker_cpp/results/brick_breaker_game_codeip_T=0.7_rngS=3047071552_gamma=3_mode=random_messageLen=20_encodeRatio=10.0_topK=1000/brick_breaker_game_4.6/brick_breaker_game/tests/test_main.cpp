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
    assert(paddle_collision == true); // Should collide at position (100, 100) vs (100, 200)
    
    // Test collision between ball and brick
    bool brick_collision = collision.detect(ball, brick);
    assert(brick_collision == true); // Should collide at position (100, 100) vs (150, 150)
    
    // Test no collision when far apart
    ball.setPosition(0, 0);
    bool no_collision = collision.detect(ball, paddle);
    assert(no_collision == false); // Should not collide at position (0, 0) vs (100, 200)
    
    // Test score update functionality
    int initial_score = score.getScore();
    score.update(10);
    int new_score = score.getScore();
    assert(new_score == initial_score + 10);
    
    // Test brick destruction
    assert(brick.isDestroyed() == false); // Initially not destroyed
    brick.destroy();
    assert(brick.isDestroyed() == true); // Should be destroyed after calling destroy()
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