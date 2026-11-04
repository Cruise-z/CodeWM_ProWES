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

// Game run method implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Check collision
        if (collision_.detect(ball_, paddle_)) {
            std::cout << "Ball hit paddle!" << std::endl;
            // Update score
            score_.update(10);
        }
        
        // Check if ball hits brick
        if (collision_.detect(ball_, brick_)) {
            std::cout << "Ball hit brick!" << std::endl;
            brick_.destroy();
            score_.update(50);
        }
        
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_.getScore() << std::endl;
}