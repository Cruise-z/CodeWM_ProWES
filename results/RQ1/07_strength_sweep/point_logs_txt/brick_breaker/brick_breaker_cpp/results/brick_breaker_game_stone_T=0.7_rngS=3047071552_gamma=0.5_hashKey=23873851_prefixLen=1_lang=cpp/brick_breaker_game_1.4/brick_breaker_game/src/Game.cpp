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

// Game loop implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYDirection();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYDirection();
            score_.update(50);
        }
        
        // Move the paddle (simple AI for demo)
        if (ball_.getX() > paddle_.getX()) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Print game state
        std::cout << "Score: " << score_.getScore() << std::endl;
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle position: (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
        std::cout << "---" << std::endl;
        
        // Simple delay for demonstration
        // In a real implementation, this would be replaced with proper timing
        if (brick_.isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
}