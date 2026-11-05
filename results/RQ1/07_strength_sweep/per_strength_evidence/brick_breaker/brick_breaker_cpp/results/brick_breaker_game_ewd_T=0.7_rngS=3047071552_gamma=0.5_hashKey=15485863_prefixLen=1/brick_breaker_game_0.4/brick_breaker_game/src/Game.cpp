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
    // Initialize game objects
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction on paddle hit
            ball_.reverseYDirection();
            
            // Update score
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball direction
            ball_.reverseYDirection();
            
            // Update score
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Reverse ball direction on wall hit
            ball_.reverseXDirection();
        }
        
        // Simple game end condition (brick destroyed)
        if (brick_.isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // In a real game, this would be replaced with proper frame rate control
        // For now, just a simple delay to prevent excessive CPU usage
        // In a real implementation, you'd use sleep or similar timing mechanisms
        // This is a placeholder for game loop timing
    }
    
    return 0;
}