#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball),
      paddle_(paddle),
      brick_(brick),
      collision_(collision),
      score_(score) {}

// Game loop implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game state
    bool game_running = true;
    
    // Main game loop
    while (game_running) {
        // Update ball position
        ball_.move();
        
        // Update paddle position (in a real game, this would be based on input)
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision - reverse Y direction
            float new_dy = -ball_.getDY();
            ball_.setDY(new_dy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Handle brick collision - destroy brick and reverse Y direction
            brick_.destroy();
            float new_dy = -ball_.getDY();
            ball_.setDY(new_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse appropriate direction based on wall hit
            float new_dx = -ball_.getDX();
            ball_.setDX(new_dx);
        }
        
        // Check if game should end (simple condition for demo)
        if (brick_.isDestroyed()) {
            game_running = false;
        }
        
        // In a real implementation, you might want to add a small delay here
        // to control game speed and prevent excessive CPU usage
        
        // For demo purposes, we'll break after one iteration
        game_running = false;
    }
    
    std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
}