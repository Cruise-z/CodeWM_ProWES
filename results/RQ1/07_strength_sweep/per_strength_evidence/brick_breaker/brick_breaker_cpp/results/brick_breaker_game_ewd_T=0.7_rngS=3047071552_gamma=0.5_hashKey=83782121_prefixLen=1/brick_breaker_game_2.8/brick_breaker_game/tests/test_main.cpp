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
    
    // Move ball
    ball.move();
    
    // Check if position updated correctly
    assert(ball.getX() == 105);
    assert(ball.getY() == 105);
    
    std::cout << "Ball movement test passed\n";
}

// Test core rule: Paddle movement
void test_paddle_movement() {
    Paddle paddle(100, 100, 100, 20);
    
    // Move paddle up
    paddle.moveUp();
    assert(paddle.getY() == 80);
    
    // Move paddle down
    paddle.moveDown();
    assert(paddle.getY() == 100);
    
    std::cout << "Paddle movement test passed\n";
}

// Test core rule: Brick destruction
void test_brick_destruction() {
    Brick brick(100, 100, 50, 20);
    
    // Initially brick should be alive
    assert(brick.isAlive());
    
    // Destroy brick
    brick.destroy();
    
    // Brick should now be destroyed
    assert(!brick.isAlive());
    
    std::cout << "Brick destruction test passed\n";
}

// Test core rule: Collision detection
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 100, 100, 20);
    
    // No collision initially
    assert(!Collision::detect(ball, paddle));
    
    // Move ball to collide with paddle
    ball.setX(100);
    ball.setY(110); // Just touching the paddle
    
    // Should detect collision
    assert(Collision::detect(ball, paddle));
    
    std::cout << "Collision detection test passed\n";
}

// Test core rule: Score updates
void test_score_updates() {
    Score score;
    
    // Initial score should be zero
    assert(score.getPoints() == 0);
    
    // Update score
    score.update(10);
    
    // Score should be updated
    assert(score.getPoints() == 10);
    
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