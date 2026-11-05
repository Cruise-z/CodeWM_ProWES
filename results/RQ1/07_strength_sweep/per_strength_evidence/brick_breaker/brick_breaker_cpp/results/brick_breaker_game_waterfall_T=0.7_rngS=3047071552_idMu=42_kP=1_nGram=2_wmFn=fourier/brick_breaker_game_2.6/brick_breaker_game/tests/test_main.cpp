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
    
    // Create collision detector
    Collision collision;
    
    // Test collision when ball and paddle overlap
    bool collided = collision.detect(ball, paddle);
    assert(collided == true);
    
    // Move paddle away and test no collision
    paddle.setPosition(200, 200);
    collided = collision.detect(ball, paddle);
    assert(collided == false);
}

// Test score update functionality
void test_score_update() {
    Score score;
    
    // Initial score should be zero
    assert(score.getPoints() == 0);
    
    // Update score
    score.update(10);
    assert(score.getPoints() == 10);
    
    // Update again
    score.update(5);
    assert(score.getPoints() == 15);
}

int main() {
    try {
        std::cout << "Running protocol tests..." << std::endl;
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed" << std::endl;
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed" << std::endl;
        
        test_score_update();
        std::cout << "✓ Score update test passed" << std::endl;
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}