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
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.changeDirectionX();
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
        }
        
        // Simple paddle movement simulation
        if (i % 2 == 0) {
            paddle_.moveUp();
        } else {
            paddle_.moveDown();
        }
        
        // Print game state
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Score: " << score_.getPoints() << std::endl;
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}