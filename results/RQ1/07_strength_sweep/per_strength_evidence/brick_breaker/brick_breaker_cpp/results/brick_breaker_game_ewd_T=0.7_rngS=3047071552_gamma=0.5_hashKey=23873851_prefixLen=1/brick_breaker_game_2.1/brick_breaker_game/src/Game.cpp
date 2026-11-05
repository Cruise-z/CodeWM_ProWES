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

// Main game loop
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.setX(400.0f);
    ball_.setY(300.0f);
    paddle_.setX(350.0f);
    paddle_.setY(550.0f);
    brick_.setX(350.0f);
    brick_.setY(100.0f);
    
    // Game loop
    bool running = true;
    while (running) {
        // Move game objects
        ball_.move();
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float newVy = -ball_.getVelocityY();
            ball_.setVelocityY(newVy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse appropriate velocity on wall hit
            float newVx = -ball_.getVelocityX();
            float newVy = -ball_.getVelocityY();
            ball_.setVelocityX(newVx);
            ball_.setVelocityY(newVy);
        }
        
        // Check win condition (brick destroyed)
        if (brick_.isDestroyed()) {
            std::cout << "Congratulations! You destroyed the brick!" << std::endl;
            std::cout << "Final Score: " << score_.getScore() << std::endl;
            running = false;
        }
        
        // Simple delay to control game speed
        // In a real implementation, you would use proper timing mechanisms
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over. Final Score: " << score_.getScore() << std::endl;
}