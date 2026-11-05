#include <cassert>
#include <iostream>
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

// Test basic runtime wiring
void test_runtime_wiring() {
    try {
        Game game;
        // If we can create the game object, the basic wiring works
        assert(true);
    } catch (...) {
        assert(false && "Failed to create Game object");
    }
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 200, 100, 20);
    Brick brick(150, 150, 50, 20);
    
    Collision collision;
    
    // Test collision between ball and paddle
    bool hit_paddle = collision.detect(ball, paddle);
    assert(hit_paddle == true);
    
    // Test no collision between ball and brick (ball above brick)
    bool hit_brick = collision.detect(ball, brick);
    assert(hit_brick == false);
    
    // Move ball to hit brick
    ball.setPosition(160, 160);
    hit_brick = collision.detect(ball, brick);
    assert(hit_brick == true);
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed" << std::endl;
    
    test_collision_detection();
    std::cout << "✓ Collision detection test passed" << std::endl;
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}