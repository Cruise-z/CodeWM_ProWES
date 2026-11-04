#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure we can create and run the game
void test_game_initialization() {
    Game game;
    // If we can create the game without exception, initialization is successful
    assert(true); // Placeholder assertion
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 200, 100, 20);
    
    Collision collision;
    
    // Test collision when ball hits paddle
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Test no collision when ball is far from paddle
    Ball ball2(100, 300, 5, 5);
    bool noHit = collision.detect(ball2, paddle);
    assert(noHit == false);
}

// Test score update functionality
void test_score_update() {
    Score score;
    assert(score.get_points() == 0);
    
    score.update(10);
    assert(score.get_points() == 10);
    
    score.update(5);
    assert(score.get_points() == 15);
}

// Test brick destruction
void test_brick_destruction() {
    Brick brick(100, 100, 50, 20);
    assert(brick.is_destroyed() == false);
    
    brick.destroy();
    assert(brick.is_destroyed() == true);
}

int main() {
    try {
        std::cout << "Running protocol-level tests...\n";
        
        test_game_initialization();
        std::cout << "✓ Game initialization test passed\n";
        
        test_collision_detection();
        std::cout << "✓ Collision detection test passed\n";
        
        test_score_update();
        std::cout << "✓ Score update test passed\n";
        
        test_brick_destruction();
        std::cout << "✓ Brick destruction test passed\n";
        
        std::cout << "All tests passed!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}