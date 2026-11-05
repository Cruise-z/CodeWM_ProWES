#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure Game can be instantiated and run without exceptions
void test_game_instantiation() {
    try {
        Game game;
        // If we get here without exception, the basic instantiation works
        std::cout << "Game instantiation successful" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Game instantiation failed: " << e.what() << std::endl;
        assert(false && "Game instantiation should not throw");
    }
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    try {
        // Create instances for testing
        Ball ball(100, 100, 5, 5);
        Paddle paddle(100, 200, 100, 20);
        
        // Test collision when ball is at paddle position
        Collision collision;
        bool collided = collision.detect(ball, paddle);
        
        // Expected: collision should occur since ball is at paddle position
        assert(collided && "Ball should collide with paddle at same position");
        
        std::cout << "Collision detection test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false && "Collision detection should work correctly");
    }
}

// Test score updates
void test_score_update() {
    try {
        Score score;
        int initial_score = score.getScore();
        
        // Update score
        score.update(10);
        int new_score = score.getScore();
        
        assert(new_score == initial_score + 10 && "Score should increase by 10");
        
        std::cout << "Score update test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Score update test failed: " << e.what() << std::endl;
        assert(false && "Score update should work correctly");
    }
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_game_instantiation();
    test_collision_detection();
    test_score_update();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}