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
    bool hit = collision.detect(ball, paddle);
    assert(hit == true);
    
    // Test no collision when ball is far from paddle
    Ball ball2(10, 10, 2, 2);
    bool noHit = collision.detect(ball2, paddle);
    assert(noHit == false);
    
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

// Test ball movement
void test_ball_movement() {
    Ball ball(50, 50, 2, -2);
    int initial_x = ball.get_x();
    int initial_y = ball.get_y();
    
    ball.move();
    
    // After moving, position should have changed
    assert(ball.get_x() != initial_x || ball.get_y() != initial_y);
    
    std::cout << "Ball movement test passed" << std::endl;
}

// Test paddle movement
void test_paddle_movement() {
    Paddle paddle(40, 90, 20, 5);
    int initial_x = paddle.get_x();
    
    paddle.move_right();
    assert(paddle.get_x() > initial_x);
    
    paddle.move_left();
    assert(paddle.get_x() < initial_x + 20); // Should be back near original position
    
    std::cout << "Paddle movement test passed" << std::endl;
}

int main() {
    try {
        std::cout << "Starting protocol-level tests..." << std::endl;
        
        test_game_instantiation();
        test_collision_detection();
        test_score_update();
        test_brick_destruction();
        test_ball_movement();
        test_paddle_movement();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}