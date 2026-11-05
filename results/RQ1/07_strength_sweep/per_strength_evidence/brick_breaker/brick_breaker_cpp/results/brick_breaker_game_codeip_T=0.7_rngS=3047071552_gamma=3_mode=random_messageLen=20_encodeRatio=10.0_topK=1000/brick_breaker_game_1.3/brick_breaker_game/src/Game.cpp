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
    ball_.setVelocity(2, -2);
    paddle_.setPosition(350, 550);
    brick_.setPosition(200, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            int new_dy = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_dy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on hit
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            int new_dy = -ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), new_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Move paddle (simple AI - follow ball)
        if (ball_.getPositionX() > paddle_.getPositionX()) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Print current score for demonstration
        std::cout << "Score: " << score_.getPoints() << std::endl;
    }
}