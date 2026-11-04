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

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        ball_.move();
        paddle_.move(1); // Move right
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction
            int new_dx = -ball_.getDX();
            int new_dy = -ball_.getDY();
            
            // Update ball position (this is a simplified version)
            // In a real implementation, you'd want to properly handle the bounce physics
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
        }
        
        // Print current positions for debugging
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle at (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
        std::cout << "Score: " << score_.getScore() << std::endl;
        std::cout << "---" << std::endl;
    }
}