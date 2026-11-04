#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_runtime_wiring() {
    // Just verify we can create the game object
    Game game;
    assert(true); // If we get here, construction worked
}

// Test one small core rule - collision detection
void test_collision_detection() {
    // Create objects for testing
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Test simple collision detection
    // Move ball to a position where it should collide with paddle
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    // Check if collision is detected
    bool collided = collision.detect(ball, paddle);
    assert(collided == true);
    
    // Test no collision
    ball.setPosition(200, 200);
    collided = collision.detect(ball, paddle);
    assert(collided == false);
    
    // Test brick destruction
    brick.setDestroyed(false);
    assert(brick.isDestroyed() == false);
    brick.destroy();
    assert(brick.isDestroyed() == true);
    
    // Test score update
    int initial_score = score.getScore();
    score.update(10);
    assert(score.getScore() == initial_score + 10);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_runtime_wiring();
        std::cout << "✓ Runtime wiring test passed" << std::endl;
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed" << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}