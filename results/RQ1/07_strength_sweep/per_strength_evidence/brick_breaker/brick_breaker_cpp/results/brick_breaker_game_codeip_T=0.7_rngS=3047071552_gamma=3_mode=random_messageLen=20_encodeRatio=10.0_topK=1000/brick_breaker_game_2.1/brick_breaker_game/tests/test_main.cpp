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
        // If we can create the game object, the basic wiring is working
        assert(true);
    } catch (...) {
        assert(false && "Failed to initialize game");
    }
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 300, 100, 20);
    Collision collision;
    
    // Test collision when ball hits paddle
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Move ball away from paddle
    ball.setPosition(200, 200);
    hit = collision.detect(ball, paddle);
    assert(hit == false);
}

// Test score updates
void test_score_updates() {
    Score score;
    assert(score.getScore() == 0);
    
    score.update(10);
    assert(score.getScore() == 10);
    
    score.update(5);
    assert(score.getScore() == 15);
}

int main() {
    std::cout << "Running protocol-level tests...\n";
    
    test_runtime_wiring();
    std::cout << "✓ Runtime wiring test passed\n";
    
    test_collision_detection();
    std::cout << "✓ Collision detection test passed\n";
    
    test_score_updates();
    std::cout << "✓ Score update test passed\n";
    
    std::cout << "All tests passed!\n";
    return 0;
}