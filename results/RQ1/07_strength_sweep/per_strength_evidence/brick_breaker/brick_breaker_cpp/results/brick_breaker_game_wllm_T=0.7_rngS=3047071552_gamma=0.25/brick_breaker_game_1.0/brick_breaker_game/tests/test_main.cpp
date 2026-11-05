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
        // If we get here without exception, instantiation is successful
        std::cout << "Game instantiation test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Game instantiation test failed: " << e.what() << std::endl;
        assert(false && "Game instantiation should not throw");
    }
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    try {
        Ball ball(100, 100, 5, 5);
        Paddle paddle(100, 200, 100, 20);
        
        Collision collision;
        
        // Test collision when ball is touching paddle
        bool collided = collision.detect(ball, paddle);
        assert(collided && "Ball should collide with paddle when positioned correctly");
        
        // Test no collision when ball is far from paddle
        ball.setPosition(1000, 1000);
        collided = collision.detect(ball, paddle);
        assert(!collided && "Ball should not collide with paddle when far away");
        
        std::cout << "Collision detection test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Collision detection test failed: " << e.what() << std::endl;
        assert(false && "Collision detection should not throw");
    }
}

// Test score updates
void test_score_updates() {
    try {
        Score score;
        assert(score.getPoints() == 0 && "Initial score should be zero");
        
        score.update(10);
        assert(score.getPoints() == 10 && "Score should increase by 10");
        
        score.update(5);
        assert(score.getPoints() == 15 && "Score should increase by 5");
        
        std::cout << "Score update test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Score update test failed: " << e.what() << std::endl;
        assert(false && "Score updates should not throw");
    }
}

// Test brick destruction
void test_brick_destruction() {
    try {
        Brick brick(100, 100, 50, 20);
        assert(brick.isDestroyed() == false && "Brick should not be destroyed initially");
        
        brick.destroy();
        assert(brick.isDestroyed() == true && "Brick should be destroyed after calling destroy()");
        
        std::cout << "Brick destruction test passed" << std::endl;
    } catch (const std::exception& e) {
        std::cerr << "Brick destruction test failed: " << e.what() << std::endl;
        assert(false && "Brick destruction should not throw");
    }
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_game_instantiation();
    test_collision_detection();
    test_score_updates();
    test_brick_destruction();
    
    std::cout << "All tests passed!" << std::endl;
    return 0;
}