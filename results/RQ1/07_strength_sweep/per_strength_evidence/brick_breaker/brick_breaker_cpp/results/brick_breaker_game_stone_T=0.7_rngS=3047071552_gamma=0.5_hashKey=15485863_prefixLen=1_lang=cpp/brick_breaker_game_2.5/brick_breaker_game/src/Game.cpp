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
    // Initialize game objects
    ball_.setX(400);  // Center the ball horizontally
    ball_.setY(300);  // Center the ball vertically
    ball_.setVelocityX(3.0);  // Set initial horizontal velocity
    ball_.setVelocityY(3.0);  // Set initial vertical velocity
    
    paddle_.setX(350);  // Center the paddle horizontally
    paddle_.setY(550);  // Position paddle at bottom
    
    brick_.setX(350);   // Center the brick horizontally
    brick_.setY(100);   // Position brick at top
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for wall collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse vertical velocity when hitting top or bottom walls
            ball_.reverseYVelocity();
        }
        
        // Check for paddle collision
        if (collision_.detect(ball_, paddle_)) {
            collision_.handlePaddleCollision(ball_, paddle_);
        }
        
        // Check for brick collision
        if (collision_.detect(ball_, brick_)) {
            collision_.handleBrickCollision(ball_, brick_);
            score_.update(10);  // Update score when brick is hit
        }
        
        // Simple game over condition (ball falls below paddle)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Break condition for demonstration purposes
        // In a real game, this would be replaced with proper game state management
        if (score_.getPoints() >= 100) {
            std::cout << "You Win! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Small delay to control game speed (simulated)
        // In a real implementation, this would be handled by a proper game loop timing mechanism
        // For now, we'll simulate the loop running at a reasonable pace
        // This is a simplification for the protocol test environment
    }
}