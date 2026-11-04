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
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(370, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float currentDx = ball_.getVelocityX();
            float currentDy = ball_.getVelocityY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on hit
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float currentDx = ball_.getVelocityX();
            float currentDy = ball_.getVelocityY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(50);
        }
        
        // Display current score
        std::cout << "Current Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
}