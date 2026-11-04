#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_game_initialization() {
    Game game;
    // If we can create a game instance, the basic wiring is working
    assert(true); // Placeholder for actual test logic
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball;
    Paddle paddle;
    Collision collision;
    
    // Test collision detection when ball hits paddle
    // Set up initial positions
    ball.setPosition(100, 100);
    paddle.setPosition(100, 150);
    
    // Check if collision occurs
    bool collided = collision.detect(ball, paddle);
    assert(collided == true); // This should be true since they're at the same x position
    
    // Test no collision when far apart
    ball.setPosition(100, 200);
    collided = collision.detect(ball, paddle);
    assert(collided == false); // This should be false since they're far apart
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        std::cout << "All tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}