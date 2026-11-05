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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple example)
        if (i % 2 == 0) {
            paddle_.moveUp();
        } else {
            paddle_.moveDown();
        }
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.changeDirectionX();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(50);
        }
        
        // Print game state
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle at (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Score: " << score_.getPoints() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_.getPoints() << std::endl;
}