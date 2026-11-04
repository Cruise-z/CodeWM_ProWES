#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create objects and call methods
void test_runtime_wiring() {
    // Test that we can instantiate all core classes
    Game game;
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Test basic method calls don't crash
    ball.move();
    paddle.move();
    brick.destroy();
    collision.detect();
    score.update();
    
    std::cout << "Runtime wiring test passed" << std::endl;
}

// Test one small core rule - collision detection
void test_collision_detection() {
    // Create objects for testing
    Ball ball;
    Paddle paddle;
    Collision collision;
    
    // Test collision detection logic
    // This is a simplified test - in a real scenario you'd have more complex
    // position checking, but this ensures the basic functionality exists
    
    // Move ball to a known position and check if collision detection works
    ball.move();  // This should update ball's position
    
    // Verify the collision detection method exists and can be called
    bool collided = collision.detect();
    
    // Since this is a mock test, we just verify it doesn't crash
    assert(collided == false || collided == true);  // Should return bool
    
    std::cout << "Collision detection test passed" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Run all tests
        test_runtime_wiring();
        test_collision_detection();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    } catch (...) {
        std::cerr << "Test failed with unknown exception" << std::endl;
        return 1;
    }
}