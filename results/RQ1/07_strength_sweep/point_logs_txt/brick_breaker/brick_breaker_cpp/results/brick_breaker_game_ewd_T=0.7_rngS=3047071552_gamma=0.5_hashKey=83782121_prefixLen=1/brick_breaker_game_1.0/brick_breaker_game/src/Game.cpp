#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

// Run method implementation
int Game::run() {
    // Initialize game state
    ball_.setPosition(400, 300);  // Center the ball
    paddle_.setPosition(350, 550); // Position paddle at bottom
    brick_.setPosition(300, 100);  // Position brick at top
    
    // Set initial velocities
    ball_.setVelocity(2.0f, -2.0f);
    
    // Main game loop
    bool gameRunning = true;
    while (gameRunning) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Handle wall collision
            if (ball_.getX() <= ball_.getRadius() || 
                ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseXVelocity();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseYVelocity();
            }
            // Game over condition - ball hits bottom
            if (ball_.getY() >= 600 - ball_.getRadius()) {
                gameRunning = false;
                break;
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYVelocity();
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYVelocity();
            score_.update(10);
        }
        
        // Break condition - all bricks destroyed
        if (brick_.isDestroyed()) {
            gameRunning = false;
        }
        
        // In a real implementation, this would be replaced with actual game loop timing
        // For now, we'll just simulate a simple loop
        break; // Simple simulation - in real game this would be more complex
    }
    
    // Return success code
    return 0;
}