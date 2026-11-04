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
    std::cout << "Game instantiation test passed\n";
}

// Test core rule: Ball movement logic
void test_ball_movement() {
    Ball ball(100, 100, 5, 5);
    
    // Test initial position
    assert(ball.getX() == 100);
    assert(ball.getY() == 100);
    
    // Test movement
    ball.move();
    assert(ball.getX() == 105);
    assert(ball.getY() == 105);
    
    std::cout << "Ball movement test passed\n";
}

// Test core rule: Paddle movement logic
void test_paddle_movement() {
    Paddle paddle(100, 100, 10, 50);
    
    // Test initial position
    assert(paddle.getX() == 100);
    assert(paddle.getY() == 100);
    
    // Test moving up
    paddle.moveUp();
    assert(paddle.getY() == 95);
    
    // Test moving down
    paddle.moveDown();
    assert(paddle.getY() == 100);
    
    std::cout << "Paddle movement test passed\n";
}

// Test core rule: Brick destruction logic
void test_brick_destruction() {
    Brick brick(100, 100, 50, 20, true);
    
    // Test initial state
    assert(brick.isDestroyed() == false);
    
    // Test destruction
    brick.destroy();
    assert(brick.isDestroyed() == true);
    
    std::cout << "Brick destruction test passed\n";
}

// Test core rule: Collision detection
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 100, 10, 50);
    
    // Test collision - should detect when ball is at same position as paddle
    bool collision = Collision::detect(ball, paddle);
    assert(collision == true);
    
    // Move ball away
    ball.move();
    collision = Collision::detect(ball, paddle);
    assert(collision == false);
    
    std::cout << "Collision detection test passed\n";
}

// Test core rule: Score updates
void test_score_updates() {
    Score score(0);
    
    // Test initial score
    assert(score.getValue() == 0);
    
    // Test incrementing score
    score.update(10);
    assert(score.getValue() == 10);
    
    // Test multiple increments
    score.update(5);
    assert(score.getValue() == 15);
    
    std::cout << "Score updates test passed\n";
}

int main() {
    try {
        std::cout << "Starting protocol-level tests...\n";
        
        test_game_instantiation();
        test_ball_movement();
        test_paddle_movement();
        test_brick_destruction();
        test_collision_detection();
        test_score_updates();
        
        std::cout << "All tests passed successfully!\n";
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}