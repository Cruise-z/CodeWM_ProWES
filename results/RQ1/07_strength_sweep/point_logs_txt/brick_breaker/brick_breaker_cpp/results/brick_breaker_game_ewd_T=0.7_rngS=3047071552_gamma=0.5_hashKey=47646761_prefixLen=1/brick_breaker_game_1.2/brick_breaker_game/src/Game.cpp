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
    // Initialize game components
    ball_.reset(400, 300);
    paddle_.reset(350, 550);
    brick_.reset(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction on collision with paddle
            ball_.reset(ball_.getX(), ball_.getY());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reset ball position after hitting brick
            ball_.reset(400, 300);
        }
        
        // Simple exit condition for demo purposes
        if (brick_.isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
    }
}