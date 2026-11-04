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
    brick_.setX(360.0f);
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
            float new_vy = -ball_.getVelocityY();
            ball_.setVelocityY(new_vy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float new_vy = -ball_.getVelocityY();
            ball_.setVelocityY(new_vy);
            
            // Update score
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse ball's horizontal velocity on side wall collision
            float new_vx = -ball_.getVelocityX();
            ball_.setVelocityX(new_vx);
        }
        
        // Check if game should end (simple condition)
        if (ball_.getY() > 600.0f) {
            running = false;
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
        }
        
        // Simple delay to control game speed
        // In a real implementation, you might use a proper timer or frame rate control
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}