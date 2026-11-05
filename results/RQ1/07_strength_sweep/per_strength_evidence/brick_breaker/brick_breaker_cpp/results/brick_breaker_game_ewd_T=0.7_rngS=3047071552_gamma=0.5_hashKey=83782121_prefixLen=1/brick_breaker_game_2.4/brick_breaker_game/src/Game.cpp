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
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (Collision::detect(ball_, paddle_)) {
            // Handle paddle collision
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        if (Collision::detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
            std::cout << "Brick destroyed! Score: " << score_.getValue() << std::endl;
        }
        
        // Simple game termination condition for demo purposes
        if (brick_.isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score_.getValue() << std::endl;
            break;
        }
    }
}