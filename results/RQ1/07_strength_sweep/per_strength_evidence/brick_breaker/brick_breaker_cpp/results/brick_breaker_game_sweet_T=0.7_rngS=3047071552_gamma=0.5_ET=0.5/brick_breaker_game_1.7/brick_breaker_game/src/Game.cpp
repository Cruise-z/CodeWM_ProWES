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
    paddle_.setSize(100, 10);
    paddle_.setSpeed(5.0f);
    brick_.setPosition(300, 100);
    brick_.setSize(80, 20);
    
    // Game loop
    bool running = true;
    while (running) {
        // Handle input (simplified for this example)
        // In a real implementation, this would check for user input
        
        // Move game objects
        ball_.move();
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float currentDx = ball_.getVelocityX();
            float currentDy = ball_.getVelocityY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float currentDx = ball_.getVelocityX();
            float currentDy = ball_.getVelocityY();
            ball_.setVelocity(currentDx, -currentDy);
            
            // Update score
            score_.update(50);
        }
        
        // Simple win/lose conditions (simplified)
        if (ball_.getPositionY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            running = false;
        }
        
        if (!brick_.isAlive()) {
            std::cout << "Level Complete! Final Score: " << score_.getPoints() << std::endl;
            running = false;
        }
        
        // In a real implementation, we'd have proper timing and rendering here
        // For this example, we'll just simulate a simple loop
        break; // Exit after one iteration for simplicity
    }
}