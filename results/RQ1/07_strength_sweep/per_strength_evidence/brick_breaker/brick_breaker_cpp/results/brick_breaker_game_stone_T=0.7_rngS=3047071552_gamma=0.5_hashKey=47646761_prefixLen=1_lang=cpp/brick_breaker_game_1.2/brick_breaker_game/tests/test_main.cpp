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
    // If we can construct the game without exception, initialization is good
    assert(true); // Placeholder for actual test logic
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 200, 100, 20);
    
    Collision collision;
    
    // Test case where ball hits paddle
    ball.set_x(100);
    ball.set_y(195);
    ball.set_dx(5);
    ball.set_dy(5);
    
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Test case where ball misses paddle
    ball.set_x(200);
    ball.set_y(195);
    ball.set_dx(5);
    ball.set_dy(5);
    
    hit = collision.detect(ball, paddle);
    assert(hit == false);
}

// Test score updates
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
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
    
    return 0;
}