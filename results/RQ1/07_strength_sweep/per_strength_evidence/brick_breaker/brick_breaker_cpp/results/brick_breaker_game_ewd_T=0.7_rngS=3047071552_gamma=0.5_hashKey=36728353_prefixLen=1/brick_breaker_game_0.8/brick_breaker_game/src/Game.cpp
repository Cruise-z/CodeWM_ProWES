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
    ball_.setX(400);
    ball_.setY(300);
    ball_.setDX(5);
    ball_.setDY(5);
    
    paddle_.setX(350);
    paddle_.setY(550);
    
    brick_.setX(300);
    brick_.setY(100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setDY(-ball_.getDY());
            score_.update(10); // Add points for hitting paddle
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and reverse ball direction
            brick_.destroy();
            ball_.setDY(-ball_.getDY());
            score_.update(50); // Add points for destroying brick
        }
        
        // Check if ball went below paddle (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Check if brick is destroyed (win condition)
        if (!brick_.isAlive()) {
            std::cout << "You Win! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (int i = 0; i < 1000000; ++i) {
            // Busy wait for demonstration purposes
        }
    }
}