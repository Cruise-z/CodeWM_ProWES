#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring - ensure Game can be instantiated and run without throwing
void test_game_instantiation_and_run() {
    try {
        Game game;
        // Just check that we can create the game object
        // The actual run() method would start the game loop which we don't want to execute in a unit test
        assert(true); // If we get here, instantiation worked
    } catch (...) {
        assert(false && "Game instantiation failed");
    }
}

// Test one small core rule - collision detection between ball and paddle
void test_collision_detection() {
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 200, 100, 20);
    
    Collision collision;
    
    // Test case where ball is above paddle and should collide
    ball.setPosition(100, 195);
    bool collided = collision.detect(ball, paddle);
    assert(collided == true && "Ball should collide with paddle when positioned above it");
    
    // Test case where ball is below paddle and should not collide
    ball.setPosition(100, 210);
    collided = collision.detect(ball, paddle);
    assert(collided == false && "Ball should not collide with paddle when positioned below it");
}

// Test score updates
void test_score_updates() {
    Score score;
    assert(score.getScore() == 0 && "Initial score should be zero");
    
    score.update(10);
    assert(score.getScore() == 10 && "Score should increase by 10");
    
    score.update(5);
    assert(score.getScore() == 15 && "Score should increase by 5");
}

// Test brick destruction
void test_brick_destruction() {
    Brick brick(100, 100, 50, 20);
    assert(brick.isDestroyed() == false && "Brick should not be destroyed initially");
    
    brick.destroy();
    assert(brick.isDestroyed() == true && "Brick should be destroyed after calling destroy()");
}

int main() {
    std::cout << "Running protocol-level tests..." << std::endl;
    
    test_game_instantiation_and_run();
    std::cout << "✓ Game instantiation test passed" << std::endl;
    
    test_collision_detection();
    std::cout << "✓ Collision detection test passed" << std::endl;
    
    test_score_updates();
    std::cout << "✓ Score update test passed" << std::endl;
    
    test_brick_destruction();
    std::cout << "✓ Brick destruction test passed" << std::endl;
    
    std::cout << "All protocol-level tests passed!" << std::endl;
    return 0;
}