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
    ball_.reset();
    paddle_.reset();
    brick_.reset();
    score_.reset();
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_)) {
            // Handle wall collision
            ball_.setVelocity(-ball_.getVelocityX(), ball_.getVelocityY());
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reverse ball's vertical velocity on brick hit
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
        }
        
        // Simple win condition: if brick is destroyed, reset it
        if (brick_.isDestroyed()) {
            brick_.reset();
        }
        
        // Break condition - in a real game this would be more complex
        // For this simple implementation, we'll just break after a few iterations
        // In a full implementation, this would be replaced with proper game state checking
        break;
    }
}