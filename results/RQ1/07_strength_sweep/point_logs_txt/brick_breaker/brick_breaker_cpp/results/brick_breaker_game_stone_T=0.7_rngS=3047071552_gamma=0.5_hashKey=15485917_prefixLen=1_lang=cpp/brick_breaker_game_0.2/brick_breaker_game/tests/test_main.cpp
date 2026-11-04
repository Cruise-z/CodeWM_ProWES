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
    // If we can create a game object, the basic wiring works
    assert(true); // Placeholder assertion
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball;
    Paddle paddle;
    Collision collision;
    
    // Test collision between ball and paddle
    // Set up positions that would cause collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 120);
    
    bool collided = collision.detect(ball, paddle);
    assert(collided == true);
    
    // Test no collision
    ball.setPosition(100, 100);
    paddle.setPosition(100, 200);
    
    collided = collision.detect(ball, paddle);
    assert(collided == false);
}

// Test score updates
void test_score_update() {
    Score score;
    assert(score.getScore() == 0);
    
    score.update(10);
    assert(score.getScore() == 10);
    
    score.update(5);
    assert(score.getScore() == 15);
}

int main() {
    try {
        std::cout << "Running protocol tests...\n";
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        test_score_update();
        std::cout << "✓ Score update test passed\n";
        
        std::cout << "All tests passed!\n";
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}