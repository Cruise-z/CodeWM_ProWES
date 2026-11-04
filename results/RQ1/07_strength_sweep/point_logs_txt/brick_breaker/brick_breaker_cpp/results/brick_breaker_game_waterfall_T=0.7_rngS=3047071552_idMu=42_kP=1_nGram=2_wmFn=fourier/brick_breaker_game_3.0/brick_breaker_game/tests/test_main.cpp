#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <cassert>
#include <iostream>

// Test basic runtime wiring
void test_game_initialization() {
    Game game;
    // If we can create a game object, initialization is working
    assert(true); // Placeholder for actual test logic
}

// Test one small core rule: collision detection
void test_collision_detection() {
    Ball ball{10, 10, 1, 1};
    Paddle paddle{50, 200, 100, 10};
    Brick brick{100, 100, 50, 20};
    
    Collision collision;
    
    // Test collision between ball and paddle
    bool collided = collision.detect(ball, paddle);
    assert(collided == true); // Ball should collide with paddle
    
    // Test collision between ball and brick
    collided = collision.detect(ball, brick);
    assert(collided == false); // Ball should not collide with brick at this position
    
    // Move ball to brick position
    ball.setPosition(110, 110);
    collided = collision.detect(ball, brick);
    assert(collided == true); // Ball should now collide with brick
    
    std::cout << "Collision detection tests passed!" << std::endl;
}

// Test score updates
void test_score_updates() {
    Score score;
    assert(score.getPoints() == 0);
    
    score.update(10);
    assert(score.getPoints() == 10);
    
    score.update(20);
    assert(score.getPoints() == 30);
    
    std::cout << "Score update tests passed!" << std::endl;
}

int main() {
    try {
        std::cout << "Running protocol-level tests..." << std::endl;
        
        test_game_initialization();
        test_collision_detection();
        test_score_updates();
        
        std::cout << "All tests passed successfully!" << std::endl;
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Test failed with exception: " << e.what() << std::endl;
        return 1;
    }
}