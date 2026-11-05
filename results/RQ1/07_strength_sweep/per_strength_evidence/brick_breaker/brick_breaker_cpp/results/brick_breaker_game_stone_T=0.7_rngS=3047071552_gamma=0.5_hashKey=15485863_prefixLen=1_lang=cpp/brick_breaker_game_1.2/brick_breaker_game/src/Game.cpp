#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    std::cout << "Starting game...\n";
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float current_dx = ball_.getVelocityX();
            float current_dy = ball_.getVelocityY();
            ball_.setVelocity(current_dx, -current_dy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on collision
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float current_dx = ball_.getVelocityX();
            float current_dy = ball_.getVelocityY();
            ball_.setVelocity(current_dx, -current_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Move paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle_.moveRight();
        }
        
        // Print score for demonstration
        std::cout << "Score: " << score_.getScore() << "\n";
    }
    
    std::cout << "Game ended. Final score: " << score_.getScore() << "\n";
}