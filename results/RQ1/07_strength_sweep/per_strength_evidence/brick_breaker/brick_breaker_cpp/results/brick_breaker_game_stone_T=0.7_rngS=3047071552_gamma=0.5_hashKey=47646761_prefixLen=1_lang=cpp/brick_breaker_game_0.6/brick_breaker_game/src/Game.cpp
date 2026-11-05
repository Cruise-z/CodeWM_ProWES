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

// Main game loop implementation
int Game::run() {
    // Initialize game state
    ball_.setPosition(400, 300);  // Center the ball
    paddle_.setPosition(350, 550); // Position paddle at bottom
    brick_.setPosition(300, 100);  // Position brick at top
    
    // Set initial ball velocity
    ball_.setVelocity(2.0f, -2.0f);
    
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's Y velocity on paddle hit
            float currentDx = ball_.getDX();
            float currentDy = ball_.getDY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_) && !brick_.isDestroyed()) {
            // Destroy the brick
            brick_.destroy();
            
            // Reverse ball's Y velocity on brick hit
            float currentDx = ball_.getDX();
            float currentDy = ball_.getDY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(50);
        }
        
        // Check if ball hits the bottom of the screen (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // Check if all bricks are destroyed (win condition)
        if (brick_.isDestroyed()) {
            std::cout << "You Win! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // In a real implementation, this would be replaced with proper game loop timing
        // For now, we'll just simulate a simple loop
        break; // Simplified for this example
    }
    
    return 0;
}