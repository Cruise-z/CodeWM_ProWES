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

// Test core rule: Ball movement
void test_ball_movement() {
    Ball ball(100, 100, 5, 5);
    
    // Move ball and verify position changes
    ball.move();
    assert(ball.getX() == 105);  // dx = 5
    assert(ball.getY() == 105);  // dy = 5
    
    // Move again
    ball.move();
    assert(ball.getX() == 110);  // dx = 5
    assert(ball.getY() == 110);  // dy = 5
    
    std::cout << "Ball movement test passed\n";
}

// Test core rule: Paddle movement
void test_paddle_movement() {
    Paddle paddle(100, 100, 10, 50);
    
    // Move paddle up
    paddle.moveUp();
    assert(paddle.getY() == 95);  // dy = -5
    
    // Move paddle down
    paddle.moveDown();
    assert(paddle.getY() == 100);  // dy = 5
    
    std::cout << "Paddle movement test passed\n";
}

// Test core rule: Brick destruction
void test_brick_destruction() {
    Brick brick(100, 100, 50, 20, true);  // brick is initially alive
    
    // Verify brick is alive
    assert(brick.isAlive());
    
    // Destroy brick
    brick.destroy();
    
    // Verify brick is now dead
    assert(!brick.isAlive());
    
    std::cout << "Brick destruction test passed\n";
}

// Test core rule: Collision detection
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 100, 10, 50);
    
    // Test collision - ball at same position as paddle
    bool collision = Collision::detect(ball, paddle);
    assert(collision == true);
    
    // Move ball away
    ball.move();
    ball.move();
    ball.move();
    ball.move();
    ball.move();
    
    // Test no collision
    collision = Collision::detect(ball, paddle);
    assert(collision == false);
    
    std::cout << "Collision detection test passed\n";
}

// Test core rule: Score updates
void test_score_updates() {
    Score score(0);
    
    // Verify initial score
    assert(score.getPoints() == 0);
    
    // Update score
    score.update(10);
    assert(score.getPoints() == 10);
    
    // Update score again
    score.update(5);
    assert(score.getPoints() == 15);
    
    std::cout << "Score update test passed\n";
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