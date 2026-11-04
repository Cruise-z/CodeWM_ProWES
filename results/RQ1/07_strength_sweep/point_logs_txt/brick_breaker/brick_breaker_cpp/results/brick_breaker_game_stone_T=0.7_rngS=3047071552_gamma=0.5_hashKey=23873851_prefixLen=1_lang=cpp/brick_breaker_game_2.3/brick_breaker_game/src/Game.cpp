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
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse Y velocity on collision with paddle
            float current_dx = ball_.getVelocityX();
            float current_dy = ball_.getVelocityY();
            ball_.setVelocity(current_dx, -current_dy);
            
            // Update score
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on collision
            brick_.destroy();
            
            // Reverse Y velocity on collision with brick
            float current_dx = ball_.getVelocityX();
            float current_dy = ball_.getVelocityY();
            ball_.setVelocity(current_dx, -current_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Display current score
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game Over!" << std::endl;
}