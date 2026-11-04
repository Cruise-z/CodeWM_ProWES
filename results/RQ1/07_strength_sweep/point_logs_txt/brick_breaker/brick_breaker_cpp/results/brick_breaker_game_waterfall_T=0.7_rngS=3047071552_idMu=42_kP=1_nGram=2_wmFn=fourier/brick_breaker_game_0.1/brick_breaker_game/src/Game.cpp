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
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (for demo purposes)
        paddle_.move();
        
        // Check collision between ball and paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on collision
            float new_velocity_y = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_velocity_y);
            
            // Update score
            score_.update(10);
        }
        
        // Check collision between ball and brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical velocity on collision
            float new_velocity_y = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_velocity_y);
            
            // Update score
            score_.update(50);
        }
        
        // Print current score for demonstration
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game Over!" << std::endl;
}