#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check for collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical direction
            float current_dy = ball_.getDY();
            ball_.setVelocity(ball_.getDX(), -current_dy);
            
            // Update score
            score_.update(10);
        }
        
        // Check for collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical direction
            float current_dy = ball_.getDY();
            ball_.setVelocity(ball_.getDX(), -current_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game state management
        if (score_.getScore() >= 100) {
            std::cout << "Level Complete! Final Score: " << score_.getScore() << std::endl;
            break;
        }
    }
    
    return 0;
}