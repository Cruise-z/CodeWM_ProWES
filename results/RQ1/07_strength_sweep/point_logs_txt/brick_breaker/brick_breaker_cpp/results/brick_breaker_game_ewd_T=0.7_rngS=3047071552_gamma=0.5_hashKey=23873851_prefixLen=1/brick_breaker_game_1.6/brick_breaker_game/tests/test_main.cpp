#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure Game can be instantiated and run without throwing
void test_game_instantiation() {
    try {
        Game game;
        // If we get here without exception, instantiation is successful
        std::cout << "Game instantiation test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Game instantiation test failed: " << e.what() << std::endl;
        assert(false);
    }
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    try {
        // Create objects with default values
        Ball ball;
        Paddle paddle;
        Collision collision;
        
        // Set up initial positions for testing
        ball.setPosition(100, 100);
        ball.setVelocity(5, 5);
        paddle.setPosition(100, 90);
        paddle.setSize(80, 10);
        
        // Check if collision occurs
        bool collided = collision.detect(ball, paddle);
        
        // Expected behavior: collision should occur since ball is near paddle
        assert(collided == true);
        std::cout << "Collision detection test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false);
    }
}

// Test score update functionality
void test_score_update() {
    try {
        Score score;
        int initial_score = score.getScore();
        
        // Update score
        score.update(10);
        int new_score = score.getScore();
        
        // Verify score was updated correctly
        assert(new_score == initial_score + 10);
        std::cout << "Score update test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Score update test failed: " << e.what() << std::endl;
        assert(false);
    }
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        // Run all tests
        test_game_instantiation();
        test_collision_detection();
        test_score_update();
        
        std::cout << "All tests passed!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test execution failed: " << e.what() << std::endl;
        return 1;
    }
}