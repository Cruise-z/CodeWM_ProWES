#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure Game can be instantiated and run without crashing
void test_game_instantiation() {
    Game game;
    // If we get here without exception, instantiation is successful
    std::cout << "Game instantiation test passed" << std::endl;
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    Ball ball(50, 50, 2, -2);
    Paddle paddle(40, 90, 20, 5);
    Collision collision;
    
    // Test collision when ball hits paddle
    bool collided = collision.detect(ball, paddle);
    assert(collided == true);
    
    // Test no collision when ball is far from paddle
    Ball ball2(10, 10, 2, 2);
    bool no_collision = collision.detect(ball2, paddle);
    assert(no_collision == false);
    
    std::cout << "Collision detection test passed" << std::endl;
}

// Test score update functionality
void test_score_update() {
    Score score;
    assert(score.get_points() == 0);
    
    score.update(10);
    assert(score.get_points() == 10);
    
    score.update(5);
    assert(score.get_points() == 15);
    
    std::cout << "Score update test passed" << std::endl;
}

// Test brick destruction
void test_brick_destruction() {
    Brick brick(10, 10, 20, 10);
    assert(brick.is_destroyed() == false);
    
    brick.destroy();
    assert(brick.is_destroyed() == true);
    
    std::cout << "Brick destruction test passed" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_game_instantiation();
        test_collision_detection();
        test_score_update();
        test_brick_destruction();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}