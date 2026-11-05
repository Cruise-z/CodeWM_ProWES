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
    paddle_.setPosition(370, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Move paddle (in a real implementation, this would be controlled by input)
        paddle_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reset ball position after brick destruction
            ball_.setPosition(400, 300);
            ball_.setVelocity(2.0f, -2.0f);
        }
        
        // Simple exit condition for demo purposes
        if (score_.getPoints() >= 100) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
    }
}