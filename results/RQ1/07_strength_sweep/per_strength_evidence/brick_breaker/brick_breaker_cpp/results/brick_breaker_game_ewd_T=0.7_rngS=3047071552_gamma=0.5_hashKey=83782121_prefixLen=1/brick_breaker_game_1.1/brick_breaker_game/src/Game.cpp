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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball and paddle
        ball_.move();
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float current_vy = ball_.getVelocityY();
            ball_.setVelocity(ball_.getVelocityX(), -current_vy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(50);
        }
        
        // Check if ball hits bottom of screen (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final score: " << score_.getScore() << std::endl;
            break;
        }
        
        // Display current score
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}