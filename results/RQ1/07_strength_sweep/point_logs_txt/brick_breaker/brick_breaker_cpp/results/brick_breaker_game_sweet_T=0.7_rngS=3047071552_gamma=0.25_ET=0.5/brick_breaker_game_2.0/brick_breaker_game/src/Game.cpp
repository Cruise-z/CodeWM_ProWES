#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop simulation
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYVelocity();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYVelocity();
            score_.update(50);
        }
        
        // Move paddle (simple AI)
        if (ball_.getY() > 300) {
            paddle_.moveDown();
        } else {
            paddle_.moveUp();
        }
        
        // Print game state
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle position: (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
        std::cout << "Score: " << score_.getScore() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended! Final score: " << score_.getScore() << std::endl;
}