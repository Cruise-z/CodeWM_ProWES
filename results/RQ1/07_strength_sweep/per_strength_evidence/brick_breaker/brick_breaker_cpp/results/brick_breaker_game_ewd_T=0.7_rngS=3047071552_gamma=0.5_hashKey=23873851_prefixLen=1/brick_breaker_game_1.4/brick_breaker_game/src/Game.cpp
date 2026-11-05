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
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(3, -3);
    paddle_.setPosition(360, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 frames for testing
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float new_velocity_y = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_velocity_y);
            
            // Update score
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float new_velocity_y = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_velocity_y);
            
            // Update score
            score_.update(50);
        }
        
        // Move paddle (simple AI for testing)
        if (i % 2 == 0) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Print current state for debugging
        std::cout << "Frame " << i << ": Ball(" << ball_.getX() << ", " << ball_.getY() 
                  << "), Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_.getScore() << std::endl;
}