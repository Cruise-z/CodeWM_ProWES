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
    bool collided = collision.detect(ball, paddle);
    assert(collided == true);
    
    // Test no collision between ball and brick (ball is above brick)
    collided = collision.detect(ball, brick);
    assert(collided == false);
    
    // Move ball to hit brick
    ball.setPosition(160, 160);
    collided = collision.detect(ball, brick);
    assert(collided == true);
    
    // Test brick destruction
    assert(brick.isDestroyed() == false);
    brick.destroy();
    assert(brick.isDestroyed() == true);
    
    // Test score update
    Score score;
    assert(score.getPoints() == 0);
    score.update(10);
    assert(score.getPoints() == 10);
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    test_collision_detection();
    std::cout << "✓ Collision detection test passed\n";
    
    std::cout << "All tests passed!\n";
    return 0;
}