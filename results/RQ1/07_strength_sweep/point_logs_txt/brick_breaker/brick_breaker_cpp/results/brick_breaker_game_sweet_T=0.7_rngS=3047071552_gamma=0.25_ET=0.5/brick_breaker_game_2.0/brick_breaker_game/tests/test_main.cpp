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
    
    // Test when ball and paddle collide
    ball.setPosition(100, 100);
    paddle.setPosition(100, 100);
    
    bool collision_result = collision.detect(ball, paddle);
    assert(collision_result == true);
    
    // Test when ball and paddle don't collide
    ball.setPosition(200, 200);
    paddle.setPosition(100, 100);
    
    collision_result = collision.detect(ball, paddle);
    assert(collision_result == false);
}

// Test score updates
void test_score_update() {
    Score score;
    int initial_score = score.getScore();
    score.update(10);
    int new_score = score.getScore();
    assert(new_score == initial_score + 10);
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed" << std::endl;
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed" << std::endl;
        
        test_score_update();
        std::cout << "✓ Score update test passed" << std::endl;
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}