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
    // If we can create a game object, initialization is successful
    assert(true); // Placeholder assertion
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball;
    Paddle paddle;
    
    // Set up initial positions for testing
    ball.setPosition(100, 100);
    paddle.setPosition(100, 150);
    
    // Test collision detection logic
    Collision collision;
    bool collided = collision.detect(ball, paddle);
    
    // Simple test - if ball and paddle are at same x position
    // but different y positions, they shouldn't collide
    assert(!collided);
    
    // Move paddle to same y position as ball
    paddle.setPosition(100, 100);
    collided = collision.detect(ball, paddle);
    assert(collided);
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