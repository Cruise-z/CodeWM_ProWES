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
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.updatePosition(400.0f, 300.0f);
    ball_.updateVelocity(2.0f, -2.0f);
    paddle_.updatePosition(350.0f, 550.0f);
    brick_.updatePosition(350.0f, 100.0f);
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle_.moveRight();
        }
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.updateVelocity(ball_.getDX(), -ball_.getDY());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.updateVelocity(ball_.getDX(), -ball_.getDY());
            score_.update(50);
        }
        
        // Print current score
        std::cout << "Score: " << score_.getScore() << std::endl;
        
        // Simple delay for demonstration
        // In a real game, this would be replaced with proper timing
        for (volatile int j = 0; j < 1000000; ++j);
    }
    
    std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
}