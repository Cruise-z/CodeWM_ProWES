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
    ball_.setX(400.0f);  // Center the ball horizontally
    ball_.setY(300.0f);  // Center the ball vertically
    ball_.setVelocity(2.0f, -2.0f);  // Set initial velocity
    
    paddle_.setX(50.0f);  // Position paddle on left side
    paddle_.setY(250.0f);  // Center the paddle vertically
    
    brick_.setX(600.0f);  // Position brick on right side
    brick_.setY(250.0f);  // Center the brick vertically
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse vertical direction on wall collision
            ball_.setDy(-ball_.getDy());
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse horizontal direction on paddle collision
            ball_.setDx(-ball_.getDx());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Reverse horizontal direction on brick collision
            ball_.setDx(-ball_.getDx());
            // Destroy the brick
            brick_.destroy();
            // Update score
            score_.update(10);
        }
        
        // Simple exit condition - if brick is destroyed, end game
        if (brick_.isDestroyed()) {
            break;
        }
        
        // Small delay to control game speed (in a real game, this would be handled by a proper game loop)
        // For simplicity, we'll just break after one iteration
        break;
    }
    
    // Display final score
    std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
}