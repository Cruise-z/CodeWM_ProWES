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
    assert(true); // If we get here, the constructor worked
}

// Test one small core rule: collision detection
void test_collision_detection() {
    // Create objects for testing
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Test that collision detection can be called
    // This is a simple test - we're just checking that the interface works
    bool result = collision.detect(ball, paddle);
    assert(result == false); // Default behavior for non-colliding objects
    
    // Test with brick collision
    bool brick_result = collision.detect(ball, brick);
    assert(brick_result == false); // Default behavior for non-colliding objects
    
    std::cout << "Collision detection tests passed!" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Test basic runtime wiring
        test_runtime_wiring();
        std::cout << "Runtime wiring test passed!" << std::endl;
        
        // Test one small core rule
        test_collision_detection();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}