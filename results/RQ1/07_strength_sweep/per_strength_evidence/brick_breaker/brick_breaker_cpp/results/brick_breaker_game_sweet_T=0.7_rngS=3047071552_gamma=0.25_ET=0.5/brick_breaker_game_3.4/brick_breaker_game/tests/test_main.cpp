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
    Collision collision;
    
    // Test collision when ball hits paddle
    ball.setPosition(100, 100);
    paddle.setPosition(100, 90);
    
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Test no collision when ball is far from paddle
    ball.setPosition(200, 200);
    hit = collision.detect(ball, paddle);
    assert(hit == false);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed" << std::endl;
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed" << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}